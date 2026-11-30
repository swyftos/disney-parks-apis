package com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class FamilyAndFriendsEmbedFlutterFragment$configureFlutterEngine$dispatcher$1 extends FunctionReferenceImpl implements Function1<Result<? extends Unit>, Unit> {
    FamilyAndFriendsEmbedFlutterFragment$configureFlutterEngine$dispatcher$1(Object obj) {
        super(1, obj, FamilyAndFriendsEmbedFlutterFragment.class, "logPigeonResult", "logPigeonResult(Ljava/lang/Object;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m110invoke(((Result) obj).unbox-impl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m110invoke(Object obj) {
        ((FamilyAndFriendsEmbedFlutterFragment) ((CallableReference) this).receiver).logPigeonResult(obj);
    }
}
