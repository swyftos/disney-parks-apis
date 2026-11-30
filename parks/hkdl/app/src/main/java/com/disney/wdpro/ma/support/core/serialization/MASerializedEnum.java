package com.disney.wdpro.ma.support.core.serialization;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Target({ElementType.PARAMETER, ElementType.TYPE_PARAMETER})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\f\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003R\u0013\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/core/serialization/MASerializedEnum;", MMEConstants.EMPTY, "clazz", "Lkotlin/reflect/KClass;", "()Ljava/lang/Class;", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.TYPE_PARAMETER, AnnotationTarget.PROPERTY, AnnotationTarget.VALUE_PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention(AnnotationRetention.RUNTIME)
public @interface MASerializedEnum {
    Class<?> clazz();
}
