package lg0;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import wg0.g;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class a extends Fragment implements TraceFieldInterface {
    public Trace a;

    public static a h0(int[] iArr, String str, int i, String str2, int i2, int i3) {
        a aVar = new a();
        Bundle bundle = new Bundle();
        bundle.putIntArray("ARG_IMAGE_LIST", iArr);
        bundle.putString("ARG_TITLE", str);
        bundle.putString("ARG_MESSAGE", str2);
        bundle.putInt("ARG_TITLE_TEXT_APPEARANCE", i);
        bundle.putInt("ARG_MESSAGE_TEXT_APPEARANCE", i2);
        bundle.putInt("ARG_BACKGROUND_COLOR", i3);
        aVar.setArguments(bundle);
        return aVar;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.a, "OnboardingFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OnboardingFragment#onCreateView", (ArrayList) null);
        }
        Bundle bundleRequireArguments = requireArguments();
        View viewInflate = layoutInflater.inflate(ih0.a.i, viewGroup, false);
        viewInflate.setBackgroundColor(bundleRequireArguments.getInt("ARG_BACKGROUND_COLOR"));
        ImageView imageView = (ImageView) viewInflate.findViewById(g.instructionsImage);
        int i = bundleRequireArguments.getInt("ARG_IMAGE");
        if (i != 0) {
            imageView.setImageResource(i);
        }
        int[] intArray = bundleRequireArguments.getIntArray("ARG_IMAGE_LIST");
        if (intArray.length > 0) {
            Drawable[] drawableArr = new Drawable[intArray.length];
            for (int i2 = 0; i2 < intArray.length; i2++) {
                drawableArr[i2] = j.a.b(layoutInflater.getContext(), intArray[i2]);
            }
            imageView.setImageDrawable(new LayerDrawable(drawableArr));
        }
        TextView textView = (TextView) viewInflate.findViewById(g.instructionsTitle);
        textView.setTextAppearance(viewGroup.getContext(), bundleRequireArguments.getInt("ARG_TITLE_TEXT_APPEARANCE"));
        textView.setText(bundleRequireArguments.getString("ARG_TITLE"));
        TextView textView2 = (TextView) viewInflate.findViewById(g.instructionsMessage);
        textView2.setTextAppearance(viewGroup.getContext(), bundleRequireArguments.getInt("ARG_MESSAGE_TEXT_APPEARANCE"));
        textView2.setText(bundleRequireArguments.getString("ARG_MESSAGE"));
        TraceMachine.exitMethod();
        return viewInflate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
