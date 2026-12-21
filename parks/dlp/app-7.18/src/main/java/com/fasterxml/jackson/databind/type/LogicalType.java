package com.fasterxml.jackson.databind.type;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public enum LogicalType {
    Array,
    Collection,
    Map,
    POJO,
    Untyped,
    Integer,
    Float,
    Boolean,
    Enum,
    Textual,
    Binary,
    DateTime,
    OtherScalar;

    public static LogicalType fromClass(Class<?> cls, LogicalType logicalType) {
        if (cls.isEnum()) {
            return Enum;
        }
        if (cls.isArray()) {
            if (cls == byte[].class) {
                return Binary;
            }
            return Array;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            return Collection;
        }
        if (Map.class.isAssignableFrom(cls)) {
            return Map;
        }
        return cls == String.class ? Textual : logicalType;
    }
}
