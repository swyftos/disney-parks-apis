package com.disney.ix.sdk.api.core.serializer;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import kotlin.Metadata;

/* JADX INFO: compiled from: Serializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00030\u0007H&¢\u0006\u0002\u0010\bJ/\u0010\t\u001a\u00020\u0005\"\b\b\u0000\u0010\u0003*\u00020\u00012\u0006\u0010\u0004\u001a\u0002H\u00032\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00030\u0007H&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/ix/sdk/api/core/serializer/Serializer;", "", "fromJson", "T", Guest.DATA, "", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "toJson", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String;", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface Serializer {
    <T> T fromJson(String data, Class<? extends T> clazz);

    <T> String toJson(T data, Class<? extends T> clazz);
}
