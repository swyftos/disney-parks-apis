package com.disney.wdpro.ma.orion.compose.ui.review.detail.alert_dialog;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.i4;
import n1.j4;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0005¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/ShowCloseDialog;", "", "", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "<init>", "(Z)V", "<set-?>", "value$delegate", "Ln1/b2;", "getValue", "()Z", "setValue", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMACloseDialogComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MACloseDialogComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/ShowCloseDialog\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,229:1\n85#2:230\n117#2,2:231\n*S KotlinDebug\n*F\n+ 1 MACloseDialogComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/alert_dialog/ShowCloseDialog\n*L\n192#1:230\n192#1:231,2\n*E\n"})
public final class ShowCloseDialog {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: value$delegate, reason: from kotlin metadata */
    @NotNull
    private final b2 value;

    public ShowCloseDialog(boolean z) {
        this.value = j4.i(Boolean.valueOf(z), (i4) null, 2, (Object) null);
    }

    public final boolean getValue() {
        return ((Boolean) this.value.getValue()).booleanValue();
    }

    public final void setValue(boolean z) {
        this.value.setValue(Boolean.valueOf(z));
    }
}
