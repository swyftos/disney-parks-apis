package com.fasterxml.jackson.databind;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class AbstractTypeResolver {
    public JavaType findTypeMapping(DeserializationConfig deserializationConfig, JavaType javaType) {
        return null;
    }

    public JavaType resolveAbstractType(DeserializationConfig deserializationConfig, JavaType javaType) {
        return null;
    }

    public JavaType resolveAbstractType(DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        return resolveAbstractType(deserializationConfig, beanDescription.getType());
    }
}
