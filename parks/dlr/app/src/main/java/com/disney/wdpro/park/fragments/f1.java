package com.disney.wdpro.park.fragments;

import android.content.Context;
import com.disney.wdpro.park.t6;
import com.disney.wdpro.support.widget.tabs.HyperionTabLayout;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aU\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout;", "Landroid/content/Context;", "context", "", "textColorActive", "textColorInactive", "backgroundColorActive", "backgroundColorInactive", "tabBarColorActive", "tabBarColorInactive", "", "a", "(Lcom/disney/wdpro/support/widget/tabs/HyperionTabLayout;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class f1 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    public static final void a(@NotNull HyperionTabLayout hyperionTabLayout, @NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(hyperionTabLayout, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        hyperionTabLayout.setTabTextColor(new HyperionTabLayout.a(com.disney.wdpro.support.util.e0.b(context, str, t6.hyperion_slate_900), com.disney.wdpro.support.util.e0.b(context, str2, t6.hyperion_blue_700)));
        hyperionTabLayout.setTabBackgroundColor(new HyperionTabLayout.a(com.disney.wdpro.support.util.e0.b(context, str3, t6.white), com.disney.wdpro.support.util.e0.b(context, str4, t6.white)));
        hyperionTabLayout.setTabStripColor(new HyperionTabLayout.a(com.disney.wdpro.support.util.e0.b(context, str5, t6.hyperion_color_blue_700), com.disney.wdpro.support.util.e0.b(context, str6, t6.hyperion_color_cool_grey_100)));
    }
}
