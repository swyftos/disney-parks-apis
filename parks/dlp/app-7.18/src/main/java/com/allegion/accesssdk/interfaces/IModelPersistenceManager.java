package com.allegion.accesssdk.interfaces;

import com.amplitude.android.migration.DatabaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0006H&J\u000f\u0010\b\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\tJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/allegion/accesssdk/interfaces/IModelPersistenceManager;", "TModelFormat", "", "contains", "", "remove", "", "removeLegacyData", "retrieve", "()Ljava/lang/Object;", DatabaseConstants.STORE_TABLE_NAME, "src", "(Ljava/lang/Object;)V", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IModelPersistenceManager<TModelFormat> {
    boolean contains();

    void remove();

    void removeLegacyData();

    @Nullable
    TModelFormat retrieve();

    void store(TModelFormat src);
}
