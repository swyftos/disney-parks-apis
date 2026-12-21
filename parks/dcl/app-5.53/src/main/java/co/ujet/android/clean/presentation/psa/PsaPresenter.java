package co.ujet.android.clean.presentation.psa;

import android.os.Bundle;
import co.ujet.android.app.channel.ChannelRouter;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.smartaction.PreSessionSmartAction;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.factory.SmartActionsFactory;
import co.ujet.android.smartaction.helper.SmartActionHelper;
import co.ujet.android.smartaction.helper.SmartActionResultCallback;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/clean/presentation/psa/PsaPresenter;", "Lco/ujet/android/clean/presentation/psa/PsaContract$Presenter;", "Lco/ujet/android/smartaction/helper/SmartActionResultCallback;", "Lco/ujet/android/app/channel/ChannelRouter$Delegate;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PsaPresenter implements PsaContract.Presenter, SmartActionResultCallback, ChannelRouter.Delegate {
    public final PsaContract.View a;
    public final BiometricsVerification b;
    public final UseCaseHandler c;
    public final GetAudibleMessages d;
    public final LocalRepository e;
    public final UploadRepository f;
    public final ArrayList g;
    public final boolean h;
    public final ChannelRouter i;

    public PsaPresenter(PsaContract.View view, BiometricsVerification biometricsVerification, UseCaseHandler useCaseHandler, GetAudibleMessages getAudibleMessages, LocalRepository localRepository, UploadRepository uploadRepository, ArrayList arrayList, boolean z, ChannelRouter channelRouter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(biometricsVerification, "biometricsVerification");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getAudibleMessages, "getAudibleMessages");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(uploadRepository, "uploadRepository");
        Intrinsics.checkNotNullParameter(arrayList, "enabledSmartActions");
        Intrinsics.checkNotNullParameter(channelRouter, "channelRouter");
        this.a = view;
        this.b = biometricsVerification;
        this.c = useCaseHandler;
        this.d = getAudibleMessages;
        this.e = localRepository;
        this.f = uploadRepository;
        this.g = arrayList;
        this.h = z;
        this.i = channelRouter;
    }

    public static String a(SmartActionType smartActionType) {
        Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
        Lazy lazy = SmartActionManager.a;
        Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
        return ((PreSessionSmartAction) CollectionsKt.first(SmartActionManager.a(CollectionsKt.listOf(smartActionType)))).getTitle();
    }

    public final void b(SmartActionType smartActionType, boolean z) {
        Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
        Lazy lazy = SmartActionManager.a;
        Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
        if (z) {
            SmartActionManager.m.add(smartActionType);
        } else {
            SmartActionManager.m.remove(smartActionType);
        }
        this.a.s(this.h || SmartActionManager.m.size() == SmartActionManager.l.size());
    }

    @Override // co.ujet.android.app.channel.ChannelRouter.Delegate
    public final void a(String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        this.a.a(str, bundle);
    }

    @Override // co.ujet.android.smartaction.helper.SmartActionResultCallback
    public final void a(SmartActionType smartActionType, boolean z) {
        Intrinsics.checkNotNullParameter(smartActionType, "type");
        this.a.a(smartActionType, z);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a A[LOOP:2: B:26:0x0084->B:28:0x008a, LOOP_END] */
    public final void b() {
        String strA;
        SmartActionsFactory smartActionsFactory;
        this.e.setOngoingPsa(true);
        SmartActionsFactory smartActionsFactory2 = SmartActionManager.i;
        SmartActionsFactory smartActionsFactory3 = null;
        if (smartActionsFactory2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartActionsFactory");
            smartActionsFactory2 = null;
        }
        smartActionsFactory2.getClass();
        Collection collectionValues = SmartActionsFactory.b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "smartActionsFactory\n    …tions\n            .values");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((PreSessionSmartAction) it.next()).i();
        }
        SmartActionsFactory smartActionsFactory4 = SmartActionManager.i;
        if (smartActionsFactory4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartActionsFactory");
            smartActionsFactory4 = null;
        }
        smartActionsFactory4.getClass();
        Collection collectionValues2 = SmartActionsFactory.b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "smartActionsFactory\n    …tions\n            .values");
        if (collectionValues2.isEmpty()) {
            Lazy lazy = SmartActionManager.a;
            strA = SmartActionHelper.a();
            smartActionsFactory = SmartActionManager.i;
            if (smartActionsFactory == null) {
                Intrinsics.throwUninitializedPropertyAccessException("smartActionsFactory");
            } else {
                smartActionsFactory3 = smartActionsFactory;
            }
            smartActionsFactory3.getClass();
            Collection<PreSessionSmartAction> collectionValues3 = SmartActionsFactory.b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues3, "smartActionsFactory\n    …tions\n            .values");
            for (PreSessionSmartAction preSessionSmartAction : collectionValues3) {
                preSessionSmartAction.b(strA);
                Lazy lazy2 = SmartActionManager.a;
                Intrinsics.checkNotNullExpressionValue(preSessionSmartAction, "smartAction");
                SmartActionManager.b(preSessionSmartAction);
            }
        } else {
            Iterator it2 = collectionValues2.iterator();
            while (it2.hasNext()) {
                if (((PreSessionSmartAction) it2.next()).h()) {
                }
            }
            Lazy lazy3 = SmartActionManager.a;
            strA = SmartActionHelper.a();
            smartActionsFactory = SmartActionManager.i;
            if (smartActionsFactory == null) {
                Intrinsics.throwUninitializedPropertyAccessException("smartActionsFactory");
            } else {
                smartActionsFactory3 = smartActionsFactory;
            }
            smartActionsFactory3.getClass();
            Collection<PreSessionSmartAction> collectionValues4 = SmartActionsFactory.b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues4, "smartActionsFactory\n    …tions\n            .values");
            while (r1.hasNext()) {
                preSessionSmartAction.b(strA);
                Lazy lazy4 = SmartActionManager.a;
                Intrinsics.checkNotNullExpressionValue(preSessionSmartAction, "smartAction");
                SmartActionManager.b(preSessionSmartAction);
            }
        }
        Lazy lazy5 = SmartActionManager.a;
        ArrayList arrayList = this.g;
        Intrinsics.checkNotNullParameter(arrayList, "updatedEnabledSmartActions");
        SmartActionManager.l = arrayList;
        this.a.b(this.g);
        SmartActionManager.k();
        this.c.b(this.d, new GetAudibleMessages.RequestValues(false), new UseCase.UseCaseCallback<GetAudibleMessages.ResponseValue>() { // from class: co.ujet.android.clean.presentation.psa.PsaPresenter$loadScreenTitleAndSubtitle$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                String strB;
                AudibleMessages audibleMessages;
                AudibleMessages.AudibleMessage audibleMessageE;
                String strB2;
                AudibleMessages audibleMessages2;
                AudibleMessages.AudibleMessage audibleMessageF;
                GetAudibleMessages.ResponseValue responseValue = (GetAudibleMessages.ResponseValue) obj;
                PsaContract.View view = this.a.a;
                String str = null;
                if (responseValue == null || (audibleMessages2 = responseValue.a) == null || (audibleMessageF = audibleMessages2.f()) == null || (strB = audibleMessageF.b()) == null || strB.length() == 0) {
                    strB = null;
                }
                if (responseValue != null && (audibleMessages = responseValue.a) != null && (audibleMessageE = audibleMessages.e()) != null && (strB2 = audibleMessageE.b()) != null && strB2.length() != 0) {
                    str = strB2;
                }
                view.a(strB, str);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
            }
        });
    }

    @Override // co.ujet.android.app.channel.ChannelRouter.Delegate
    public final void a() {
        b();
    }
}
