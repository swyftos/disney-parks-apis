package com.disney.wdpro.support.dashboard;

import android.graphics.Canvas;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class TemplateViewHolderMultiCard$ItemDecorator$onDraw$drawShadow$2 extends FunctionReferenceImpl implements Function2<Canvas, View, Unit> {
    TemplateViewHolderMultiCard$ItemDecorator$onDraw$drawShadow$2(Object obj) {
        super(2, obj, TemplateViewHolderMultiCard.ItemDecorator.class, "drawShadowForAndroidPieOnwards", "drawShadowForAndroidPieOnwards(Landroid/graphics/Canvas;Landroid/view/View;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Canvas) obj, (View) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(Canvas canvas, View view) {
        Intrinsics.checkNotNullParameter(canvas, "p0");
        Intrinsics.checkNotNullParameter(view, "p1");
        ((TemplateViewHolderMultiCard.ItemDecorator) this.receiver).drawShadowForAndroidPieOnwards(canvas, view);
    }
}
