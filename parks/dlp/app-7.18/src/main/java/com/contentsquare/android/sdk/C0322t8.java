package com.contentsquare.android.sdk;

import android.view.View;
import com.amazonaws.services.s3.internal.Constants;
import com.contentsquare.android.core.communication.compose.ViewNode;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.t8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0322t8 implements Y6 {

    @NotNull
    public static final I3 b = new I3(new J3());

    @NotNull
    public final String a;

    public C0322t8(@NotNull View view, @NotNull ViewNode viewNode) {
        Intrinsics.checkNotNullParameter(view, "containerView");
        Intrinsics.checkNotNullParameter(viewNode, "view");
        String strA = b.a(view);
        Intrinsics.checkNotNullParameter(viewNode, "view");
        ArrayList arrayList = new ArrayList();
        C0312s8.a(viewNode, arrayList);
        this.a = ArraysKt.joinToString$default(new String[]{strA, CollectionsKt.joinToString$default(arrayList, ">", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)}, ">", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @Override // com.contentsquare.android.sdk.Y6
    @NotNull
    public final String a() {
        return this.a;
    }

    @Override // com.contentsquare.android.sdk.Y6
    @NotNull
    public final String b() {
        return Constants.NULL_VERSION_ID;
    }
}
