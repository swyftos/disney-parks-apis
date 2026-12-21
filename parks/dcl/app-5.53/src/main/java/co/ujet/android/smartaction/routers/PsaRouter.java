package co.ujet.android.smartaction.routers;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.channel.ChannelRouter;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.presentation.email.EmailFragment;
import co.ujet.android.clean.presentation.psa.PsaFragment;
import co.ujet.android.common.util.PsaUtil;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/routers/PsaRouter;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PsaRouter {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[ChannelType.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void a(ChannelRouter channelRouter, BaseFragment baseFragment, boolean z, ChannelType channelType, Menu menu) {
        Intrinsics.checkNotNullParameter(channelRouter, "channelRouter");
        Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (z) {
            int id = menu.getId();
            Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
            Intrinsics.checkNotNullParameter(channelType, "channelType");
            int i = PsaFragment.r;
            a(baseFragment, PsaFragment.Companion.a(channelType, id));
            return;
        }
        int iOrdinal = channelType.ordinal();
        if (iOrdinal == 1) {
            Logger.b("start instant call", new Object[0]);
            channelRouter.a(menu.getId(), (String) null);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            channelRouter.a(menu.getId());
        }
    }

    public static void a(ChannelRouter channelRouter, Context context, boolean z, String str) {
        Intrinsics.checkNotNullParameter(channelRouter, "channelRouter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "authority");
        Intrinsics.checkNotNullParameter(context, "context");
        String string = PsaUtil.Companion.b(context).getString("channel_selected", "ChannelNone");
        ChannelType channelTypeValueOf = ChannelType.valueOf(string != null ? string : "ChannelNone");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
        int i = sharedPreferences.getInt("menu_id", Integer.MIN_VALUE);
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
        String string2 = sharedPreferences2.getString("deflection_type", null);
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences3, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
        String string3 = sharedPreferences3.getString("email", null);
        int iOrdinal = channelTypeValueOf.ordinal();
        if (iOrdinal == 1) {
            channelRouter.a(i, (String) null);
            return;
        }
        if (iOrdinal == 2) {
            channelRouter.a(i);
            return;
        }
        if (iOrdinal != 3) {
            Toast.makeText(context, "Invalid channel selected and please try again", 1).show();
            return;
        }
        if (string3 == null || string3.length() == 0) {
            return;
        }
        if (z) {
            channelRouter.getClass();
            Intrinsics.checkNotNullParameter(string3, "email");
            channelRouter.a(string3, string2);
            Fragment fragment = channelRouter.a;
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
            EmailFragment emailFragment = new EmailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("customer_email", string3);
            bundle.putString("email_deflection_type", string2);
            bundle.putBoolean("deflected_from_call", false);
            emailFragment.setArguments(bundle);
            FragmentHelper.a((BaseFragment) fragment, emailFragment, "EmailFragment");
            return;
        }
        channelRouter.a(str);
    }

    public static void a(BaseFragment baseFragment, PsaFragment psaFragment) {
        if (baseFragment.isAdded()) {
            FragmentManager parentFragmentManager = baseFragment.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "from.parentFragmentManager");
            parentFragmentManager.beginTransaction().replace(R.id.fragment_container, psaFragment, "PSA Fragment").addToBackStack(baseFragment.getTag()).setTransition(4097).commitAllowingStateLoss();
        }
    }
}
