package co.ujet.android.clean.presentation.message;

import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.common.util.CustomizableLinkUtil;
import co.ujet.android.common.util.TextViewUtil;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/clean/presentation/message/MessageFragment;", "Lco/ujet/android/app/common/BaseFragment;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class MessageFragment extends BaseFragment {
    public static final /* synthetic */ int e = 0;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/clean/presentation/message/MessageFragment$Companion;", "", "", "ARGS_MESSAGE", "Ljava/lang/String;", "ARGS_TITLE", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return null;
        }
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_message, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.message);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        UjetViewStyler.styleFragmentBackground(ujetStyleP0, viewInflate);
        UjetStyle ujetStyleP1 = p0();
        Intrinsics.checkNotNullExpressionValue(textView, "messageTextView");
        UjetViewStyler.stylePrimaryText(ujetStyleP1, textView);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("title", null) : null;
        if (string == null || string.length() == 0) {
            u();
        } else {
            L(string);
        }
        getString(R.string.ujet_menu_disabled);
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("message") : null;
        if (string2 != null && string2.length() != 0) {
            if (CustomizableLinkUtil.Companion.b(string2)) {
                textView.setText(CustomizableLinkUtil.Companion.a(string2, activity, "manual_redirection"));
                textView.setClickable(true);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            } else if (Patterns.WEB_URL.matcher(string2).find()) {
                TextViewUtil.a(textView, string2, "manual_redirection");
            } else {
                textView.setText(string2);
            }
        }
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.clean.presentation.message.MessageFragment.onCreateView.1
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                MessageFragment messageFragment = MessageFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = MessageFragment.e;
                messageFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.clean.presentation.message.MessageFragment.onCreateView.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                boolean z;
                if (((Number) obj).intValue() == R.id.ujet_menu_item_exit) {
                    activity.finish();
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        return viewInflate;
    }
}
