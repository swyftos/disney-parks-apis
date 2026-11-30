package com.disney.id.android.core.swid;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000fH\u0002R$\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u000f0\u000f0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/core/swid/SWIDController;", "Lcom/disney/id/android/core/swid/SWID;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "<init>", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release$annotations", "()V", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "swidKey", C4Constants.LogDomain.DEFAULT, "getSwidKey$IdentitySDK_release", "()Ljava/lang/String;", "swid", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "set", C4Constants.LogDomain.DEFAULT, "get", "loadFromStore", "generateAnonymousSWID", "setAndStoreSWID", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSWIDController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SWIDController.kt\ncom/disney/id/android/core/swid/SWIDController\n+ 2 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n*L\n1#1,78:1\n101#2:79\n91#2:80\n*S KotlinDebug\n*F\n+ 1 SWIDController.kt\ncom/disney/id/android/core/swid/SWIDController\n*L\n61#1:79\n74#1:80\n*E\n"})
public final class SWIDController implements SWID {
    public static final int $stable = 8;

    @NotNull
    private final AtomicReference<String> swid;

    @NotNull
    private final String swidKey;

    @Inject
    public LocalStorage unsecureStorage;

    public SWIDController(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        this.swidKey = identityConfig.getClientId() + ".swid";
        this.swid = new AtomicReference<>(C4Constants.LogDomain.DEFAULT);
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        loadFromStore();
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    private final void loadFromStore() {
        String string = ((String) getUnsecureStorage$IdentitySDK_release().get(this.swidKey, C4Constants.LogDomain.DEFAULT, String.class, null)).toString();
        if (string.length() == 0) {
            string = generateAnonymousSWID();
        }
        this.swid.set(string);
    }

    private final void setAndStoreSWID(String swid) {
        getUnsecureStorage$IdentitySDK_release().put(this.swidKey, swid, String.class, null);
        this.swid.set(swid);
    }

    @Override // com.disney.id.android.core.swid.SWID
    @NotNull
    public String generateAnonymousSWID() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        setAndStoreSWID(string);
        return string;
    }

    @Override // com.disney.id.android.core.swid.SWID
    @NotNull
    public String get() {
        String str = this.swid.get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    @NotNull
    /* JADX INFO: renamed from: getSwidKey$IdentitySDK_release, reason: from getter */
    public final String getSwidKey() {
        return this.swidKey;
    }

    @NotNull
    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    @Override // com.disney.id.android.core.swid.SWID
    public void set(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        this.swid.set(swid);
    }

    public final void setUnsecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }
}
