package com.google.firebase.ktx;

import androidx.annotation.Keep;
import bd0.h;
import com.google.firebase.components.ComponentRegistrar;
import com.google.protobuf.Field;
import hc0.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonLegacyRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lhc0/c;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common-ktx"}, k = 1, mv = {1, Field.PACKED_FIELD_NUMBER, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class FirebaseCommonLegacyRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        return CollectionsKt.listOf(h.b("fire-core-ktx", "21.0.0"));
    }
}
