package com.disney.wdpro.digital_key_core.di;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigitalKeyDaggerWrapper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0007J\b\u0010\n\u001a\u00020\u0007H\u0007J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007R\u0018\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083.¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u0018\u0010\u0006\u001a\u00020\u00078\u0002@\u0002X\u0083.¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0002¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/digital_key_core/di/DigitalKeyDaggerWrapper;", "", "()V", "digitalKeyComponent", "Lcom/disney/wdpro/digital_key_core/di/DigitalKeyComponent;", "getDigitalKeyComponent$annotations", "keyCommonsComponent", "Lcom/disney/wdpro/digital_key_core/di/KeyCommonsComponent;", "getKeyCommonsComponent$annotations", "getDigitalKeyComponent", "getKeyCommonsComponent", "setComponents", "", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DigitalKeyDaggerWrapper {
    public static final DigitalKeyDaggerWrapper INSTANCE = new DigitalKeyDaggerWrapper();
    private static DigitalKeyComponent digitalKeyComponent;
    private static KeyCommonsComponent keyCommonsComponent;

    @JvmStatic
    private static /* synthetic */ void getDigitalKeyComponent$annotations() {
    }

    @JvmStatic
    private static /* synthetic */ void getKeyCommonsComponent$annotations() {
    }

    private DigitalKeyDaggerWrapper() {
    }

    @JvmStatic
    public static final void setComponents(DigitalKeyComponent digitalKeyComponent2, KeyCommonsComponent keyCommonsComponent2) {
        Intrinsics.checkNotNullParameter(digitalKeyComponent2, "digitalKeyComponent");
        Intrinsics.checkNotNullParameter(keyCommonsComponent2, "keyCommonsComponent");
        digitalKeyComponent = digitalKeyComponent2;
        keyCommonsComponent = keyCommonsComponent2;
    }

    @JvmStatic
    public static final DigitalKeyComponent getDigitalKeyComponent() {
        DigitalKeyComponent digitalKeyComponent2 = digitalKeyComponent;
        if (digitalKeyComponent2 != null) {
            return digitalKeyComponent2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("digitalKeyComponent");
        return null;
    }

    @JvmStatic
    public static final KeyCommonsComponent getKeyCommonsComponent() {
        KeyCommonsComponent keyCommonsComponent2 = keyCommonsComponent;
        if (keyCommonsComponent2 != null) {
            return keyCommonsComponent2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("keyCommonsComponent");
        return null;
    }
}
