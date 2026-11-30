package com.adobe.marketing.mobile.assurance.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nR(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\f\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/d;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/assurance/internal/d0;", "assuranceStateManager", "Lcom/adobe/marketing/mobile/assurance/internal/w0;", "uiOperationHandler", "", "c", "(Lcom/adobe/marketing/mobile/assurance/internal/d0;Lcom/adobe/marketing/mobile/assurance/internal/w0;)V", "<set-?>", "b", "Lcom/adobe/marketing/mobile/assurance/internal/d0;", "a", "()Lcom/adobe/marketing/mobile/assurance/internal/d0;", "Lcom/adobe/marketing/mobile/assurance/internal/w0;", "()Lcom/adobe/marketing/mobile/assurance/internal/w0;", "sessionUIOperationHandler", "Lcom/adobe/marketing/mobile/assurance/internal/a;", "d", "Lcom/adobe/marketing/mobile/assurance/internal/a;", "appState", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private static d0 assuranceStateManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private static w0 sessionUIOperationHandler;

    @NotNull
    public static final d a = new d();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a appState = new a();

    private d() {
    }

    @Nullable
    public final d0 a() {
        return assuranceStateManager;
    }

    @Nullable
    public final w0 b() {
        return sessionUIOperationHandler;
    }

    @JvmName(name = "initialize")
    public final synchronized void c(@NotNull d0 assuranceStateManager2, @NotNull w0 uiOperationHandler) {
        Intrinsics.checkNotNullParameter(assuranceStateManager2, "assuranceStateManager");
        Intrinsics.checkNotNullParameter(uiOperationHandler, "uiOperationHandler");
        if (assuranceStateManager == null && sessionUIOperationHandler == null) {
            assuranceStateManager = assuranceStateManager2;
            sessionUIOperationHandler = uiOperationHandler;
            return;
        }
        ld.t.f("Assurance", "AssuranceComponentRegistry", "Components already initialized.", new Object[0]);
    }
}
