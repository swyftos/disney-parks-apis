package bo.app;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements b2 {
    @Override // bo.app.b2
    public x1 a(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return j.h.c(cardId);
    }

    @Override // bo.app.b2
    public x1 b(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return j.h.a(cardId);
    }

    @Override // bo.app.b2
    public x1 c(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return j.h.b(cardId);
    }

    @Override // bo.app.b2
    public x1 d(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return j.h.d(cardId);
    }
}
