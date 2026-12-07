package com.pet.backend.model;

/**
 * 宠物的领域模型。当前使用简单的不可变记录（record），
 * 后续可扩展为 JPA 实体或映射到数据库表。
 */
public record Pet(
        Long id,
        String name,
        String type,
        Integer age,
        String description,
        String imageUrl
) {
}
