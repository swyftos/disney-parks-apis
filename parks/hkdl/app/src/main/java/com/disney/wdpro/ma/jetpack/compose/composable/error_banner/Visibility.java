package com.disney.wdpro.ma.jetpack.compose.composable.error_banner;

import com.google.ar.core.ImageMetadata;
import k1.l3;
import k1.o1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0005¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "", "", "value", "<init>", "(Z)V", "<set-?>", "value$delegate", "Lk1/o1;", "getValue", "()Z", "setValue", "ma-jetpack-compose_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAErrorBannerComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAErrorBannerComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,271:1\n85#2:272\n117#2,2:273\n*S KotlinDebug\n*F\n+ 1 MAErrorBannerComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility\n*L\n261#1:272\n261#1:273,2\n*E\n"})
public final class Visibility {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: value$delegate, reason: from kotlin metadata */
    private final o1 value;

    public Visibility(boolean z) {
        this.value = androidx.compose.runtime.d0.i(Boolean.valueOf(z), (l3) null, 2, (Object) null);
    }

    public final boolean getValue() {
        return ((Boolean) this.value.getValue()).booleanValue();
    }

    public final void setValue(boolean z) {
        this.value.setValue(Boolean.valueOf(z));
    }
}
