package com.fasterxml.jackson.annotation;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface JacksonAnnotationValue<A extends Annotation> {
    Class<A> valueFor();
}
