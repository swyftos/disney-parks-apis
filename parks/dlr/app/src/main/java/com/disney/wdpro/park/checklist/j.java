package com.disney.wdpro.park.checklist;

import android.content.Context;
import android.widget.TextView;
import androidx.lifecycle.s0;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.park.t6;
import com.disney.wdpro.support.flex.ColorUI;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/widget/TextView;", "Lcom/disney/wdpro/facility/flex/TextDTO;", "textData", "Landroid/content/Context;", "context", "", "a", "(Landroid/widget/TextView;Lcom/disney/wdpro/facility/flex/TextDTO;Landroid/content/Context;)V", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class j {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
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

    public static final void a(@NotNull TextView textView, @Nullable TextDTO textDTO, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        String text = textDTO != null ? textDTO.getText() : null;
        if (text == null) {
            text = "";
        }
        textView.setText(text);
        String accessibility = textDTO != null ? textDTO.getAccessibility() : null;
        textView.setContentDescription(accessibility != null ? accessibility : "");
        textView.setTextColor(new ColorUI(textDTO != null ? textDTO.getTextColor() : null).getColor(context, t6.black));
        textView.setBackgroundColor(new ColorUI(textDTO != null ? textDTO.getBackgroundColor() : null).getColor(context, t6.transparent));
    }
}
