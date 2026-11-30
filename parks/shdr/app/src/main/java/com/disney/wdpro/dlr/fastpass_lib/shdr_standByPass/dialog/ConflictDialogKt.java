package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/dialog/ConflictDialog$Builder;", "", "block", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/dialog/ConflictDialog;", "buildConflictDialog", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/dialog/ConflictDialog;", "dlr-fastpass-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ConflictDialogKt {
    public static final ConflictDialog buildConflictDialog(Context context, Function1 block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        ConflictDialog.Builder builder = new ConflictDialog.Builder(context);
        block.invoke(builder);
        return builder.build();
    }
}
