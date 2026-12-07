package com.pet.backend.service;

import com.pet.backend.model.Pet;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * 宠物业务服务。当前使用内存中的占位数据，
 * 方便本地运行和小程序前端联调；后续可替换为数据库访问层。
 */
@Service
public class PetService {

    private final List<Pet> pets;

    public PetService() {
        List<Pet> initialPets = new ArrayList<>();
        initialPets.add(new Pet(1L, "球球", "金毛寻回犬", 2,
                "活泼好动，喜欢接飞盘。", "https://example.com/dog1.jpg"));
        initialPets.add(new Pet(2L, "咪咪", "英国短毛猫", 1,
                "安静温顺，喜欢晒太阳。", "https://example.com/cat1.jpg"));
        initialPets.add(new Pet(3L, "小白", "垂耳兔", 1,
                "胆小怕生，爱吃胡萝卜。", "https://example.com/rabbit1.jpg"));
        this.pets = Collections.unmodifiableList(initialPets);
    }

    public List<Pet> findAll() {
        return pets;
    }

    public Optional<Pet> findById(Long id) {
        return pets.stream()
                .filter(pet -> pet.id().equals(id))
                .findFirst();
    }
}
