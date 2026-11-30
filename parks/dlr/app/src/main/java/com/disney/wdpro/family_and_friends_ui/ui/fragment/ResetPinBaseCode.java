package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\r\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinBaseCode;", "", "Lcom/disney/wdpro/commons/d;", "baseActivity", "<init>", "(Lcom/disney/wdpro/commons/d;)V", "Landroid/os/Bundle;", "savedInstanceState", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "initResetPinGuestPickerFragment$family_and_friends_ui_release", "(Landroid/os/Bundle;Lcom/disney/wdpro/aligator/c;)V", "initResetPinGuestPickerFragment", "Lcom/disney/wdpro/commons/d;", "getBaseActivity", "()Lcom/disney/wdpro/commons/d;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResetPinBaseCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final com.disney.wdpro.commons.d baseActivity;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinBaseCode$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "setClassIntent", "intent", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ScreenBaymaxDesign.Type.values().length];
                try {
                    iArr[ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ScreenBaymaxDesign.Type.NOT_SET.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ScreenBaymaxDesign.Type.BAYMAX_SCREEN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ResetPinBaseCode.INSTANCE.setClassIntent(context, new Intent(context, (Class<?>) ResetPinStackActivity.class));
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        @NotNull
        public final Intent setClassIntent(@NotNull Context context, @NotNull Intent intent) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            int i = WhenMappings.$EnumSwitchMapping$0[HelperBaymaxDesign.Companion.getDefaultBaymaxDesign(context).ordinal()];
            if (i == 1 || i == 2) {
                intent.setClass(context, ResetPinSwipeActivity.class);
                return intent;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            intent.setClass(context, ResetPinStackActivity.class);
            return intent;
        }

        private Companion() {
        }
    }

    public ResetPinBaseCode(@NotNull com.disney.wdpro.commons.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "baseActivity");
        this.baseActivity = dVar;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    @JvmStatic
    @NotNull
    public static final Intent setClassIntent(@NotNull Context context, @NotNull Intent intent) {
        return INSTANCE.setClassIntent(context, intent);
    }

    @NotNull
    public final com.disney.wdpro.commons.d getBaseActivity() {
        return this.baseActivity;
    }

    public final void initResetPinGuestPickerFragment$family_and_friends_ui_release(@Nullable Bundle savedInstanceState, @NotNull com.disney.wdpro.aligator.c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        if (savedInstanceState == null) {
            navigator.v(ResetPinGuestPickerFragment.INSTANCE.newInstance(new Bundle())).m().navigate();
        }
    }
}
