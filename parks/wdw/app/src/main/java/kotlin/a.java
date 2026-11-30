package kotlin;

import kotlin.jvm.internal.SourceDebugExtension;
import x3.h;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001c\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR \u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Lie0/a;", "", "", "resourceId", "Lx3/h;", "width", "<init>", "(Ljava/lang/String;IIF)V", "I", "getResourceId", "()I", "F", "getWidth-D9Ej5fM", "()F", "Add", "AddCondensed", "compose-wallet-button_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletButton.kt\ncom/google/wallet/button/ButtonType\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,62:1\n155#2:63\n155#2:64\n*S KotlinDebug\n*F\n+ 1 WalletButton.kt\ncom/google/wallet/button/ButtonType\n*L\n35#1:63\n36#1:64\n*E\n"})
public enum a {
    Add(b.add_to_googlewallet_button_content, h.h(280)),
    AddCondensed(b.badge_add_to_googlewallet_button_content, h.h(240));

    private final int resourceId;
    private final float width;

    a(int i, float f) {
        this.resourceId = i;
        this.width = f;
    }

    public final int getResourceId() {
        return this.resourceId;
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name and from getter */
    public final float getWidth() {
        return this.width;
    }
}
