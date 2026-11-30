package com.disney.wdpro.park.helpers;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.park.fragments.LegalDetailViewFragment;
import com.disney.wdpro.park.model.LegalEntry;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.activities.SecondLevelActivity;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LegalNavigationHelper implements LegalNavigation {
    private AnalyticsHelper analyticsHelper;
    private Context context;

    /* JADX INFO: renamed from: com.disney.wdpro.park.helpers.LegalNavigationHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$park$model$LegalEntry$LegalEntryTypes;

        static {
            int[] iArr = new int[LegalEntry.LegalEntryTypes.values().length];
            $SwitchMap$com$disney$wdpro$park$model$LegalEntry$LegalEntryTypes = iArr;
            try {
                iArr[LegalEntry.LegalEntryTypes.URL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$park$model$LegalEntry$LegalEntryTypes[LegalEntry.LegalEntryTypes.FIX_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$park$model$LegalEntry$LegalEntryTypes[LegalEntry.LegalEntryTypes.DETAIL_FRAGMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Inject
    public LegalNavigationHelper(Context context, AnalyticsHelper analyticsHelper) {
        this.context = context;
        this.analyticsHelper = analyticsHelper;
    }

    @Override // com.disney.wdpro.park.helpers.LegalNavigation
    public void goToLegalDetail(Navigator navigator, LegalEntry legalEntry) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$park$model$LegalEntry$LegalEntryTypes[legalEntry.getLegalEntryType().ordinal()];
        if (i == 1) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(TextUtils.isEmpty(legalEntry.getContentResourceString()) ? this.context.getString(legalEntry.getContentResourceId()) : legalEntry.getContentResourceString()));
            if (intent.resolveActivity(this.context.getPackageManager()) != null) {
                navigator.to(intent).navigate();
                return;
            }
            return;
        }
        if (i == 2) {
            ((IntentNavigationEntry.Builder) navigator.to(SecondLevelActivity.newIntent(this.context, navigator.to(new LegalDetailViewFragment()).noPush().build()).putExtra(LegalDetailViewFragment.TITLE_EXTRA_KEY, legalEntry.getTitleResourceId()).putExtra(LegalDetailViewFragment.CONTENT_EXTRA_KEY, legalEntry.getContentResourceId())).withAnimations(new SlidingUpAnimation())).navigate();
        } else {
            if (i != 3) {
                return;
            }
            ((IntentNavigationEntry.Builder) navigator.to(SecondLevelActivity.newIntent(this.context, navigator.to(legalEntry.getDetailFragment()).noPush().build())).withAnimations(new SlidingUpAnimation())).navigate();
        }
    }
}
