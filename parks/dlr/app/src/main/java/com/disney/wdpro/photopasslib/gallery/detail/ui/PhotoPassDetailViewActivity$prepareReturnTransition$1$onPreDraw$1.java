package com.disney.wdpro.photopasslib.gallery.detail.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PhotoPassDetailViewActivity$prepareReturnTransition$1$onPreDraw$1 extends FunctionReferenceImpl implements Function0<Unit> {
    PhotoPassDetailViewActivity$prepareReturnTransition$1$onPreDraw$1(Object obj) {
        super(0, obj, PhotoPassDetailViewActivity.class, "finishAfterTransition", "finishAfterTransition()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m227invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m227invoke() {
        ((PhotoPassDetailViewActivity) ((CallableReference) this).receiver).finishAfterTransition();
    }
}
