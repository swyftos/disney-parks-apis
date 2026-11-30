package com.disney.wdpro.smed_ui.ui.dialog;

import android.content.Context;
import com.disney.wdpro.support.acp.ACPUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/acp/ACPUtils;", "acpUtils", "Lkotlin/Function1;", "Lcom/disney/wdpro/smed_ui/ui/dialog/ConflictDialog$Builder;", "", "block", "Lcom/disney/wdpro/smed_ui/ui/dialog/ConflictDialog;", "buildConflictDialog", "(Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/smed_ui/ui/dialog/ConflictDialog;", "smed-ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ConfirmConflictDialogKt {
    public static final ConflictDialog buildConflictDialog(Context context, ACPUtils acpUtils, Function1 block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(block, "block");
        ConflictDialog.Builder builder = new ConflictDialog.Builder(context, acpUtils);
        block.invoke(builder);
        return builder.build();
    }
}
