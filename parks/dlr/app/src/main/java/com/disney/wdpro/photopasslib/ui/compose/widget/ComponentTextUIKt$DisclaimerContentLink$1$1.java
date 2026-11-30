package com.disney.wdpro.photopasslib.ui.compose.widget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d0.e2;
import j3.b3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import n1.b2;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class ComponentTextUIKt$DisclaimerContentLink$1$1 implements PointerInputEventHandler {
    final /* synthetic */ Context $context;
    final /* synthetic */ j3.e $text;
    final /* synthetic */ b2<b3> $textLayoutResult$delegate;

    ComponentTextUIKt$DisclaimerContentLink$1$1(j3.e eVar, b2<b3> b2Var, Context context) {
        this.$text = eVar;
        this.$textLayoutResult$delegate = b2Var;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(j3.e eVar, b2 b2Var, Context context, h2.e eVar2) {
        b3 b3VarDisclaimerContentLink$lambda$1 = ComponentTextUIKt.DisclaimerContentLink$lambda$1(b2Var);
        if (b3VarDisclaimerContentLink$lambda$1 == null) {
            return Unit.INSTANCE;
        }
        int iX = b3VarDisclaimerContentLink$lambda$1.x(eVar2.t());
        j3.e.d dVar = (j3.e.d) CollectionsKt.firstOrNull(eVar.k("URL", iX, iX));
        if (dVar != null) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) dVar.g())));
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
        final j3.e eVar = this.$text;
        final b2<b3> b2Var = this.$textLayoutResult$delegate;
        final Context context = this.$context;
        Object objK = e2.k(j0Var, (Function1) null, (Function1) null, (Function3) null, new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.k
            public final Object invoke(Object obj) {
                return ComponentTextUIKt$DisclaimerContentLink$1$1.invoke$lambda$0(eVar, b2Var, context, (h2.e) obj);
            }
        }, continuation, 7, (Object) null);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }
}
