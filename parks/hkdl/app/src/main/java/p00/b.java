package p00;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.common.base.p;
import rx.f;
import rx.h;
import rx.j;
import ux.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class b extends com.disney.wdpro.opp.dine.common.a implements e {
    public static final String TAG = "b";
    private a listener;
    private TextView messageTextView;
    private TextView refreshButton;

    public interface a {
        q00.b C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        ((c) r2()).f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.a
    public void onAttach(Context context) {
        super.onAttach(context);
        p.z(context instanceof a, "activity must implement " + a.class.getName());
        this.listener = (a) context;
    }

    @Override // com.disney.wdpro.opp.dine.common.a
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        TextView textView = (TextView) viewOnCreateView.findViewById(f.opp_dine_error_msg_text);
        this.messageTextView = textView;
        textView.setText(j.opp_dine_arrival_window_error_not_available_time);
        TextView textView2 = (TextView) viewOnCreateView.findViewById(f.opp_dine_error_msg_button);
        this.refreshButton = textView2;
        textView2.setText(j.opp_dine_arrival_window_refresh_button_text);
        this.refreshButton.setOnClickListener(new View.OnClickListener() { // from class: p00.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$0(view);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("extra_args_header_title")) {
            SnowballHeader snowballHeaderFindViewById = viewOnCreateView.findViewById(f.snowball_header);
            snowballHeaderFindViewById.setHeaderTitle(arguments.getString("extra_args_header_title"));
            qu.a.c(snowballHeaderFindViewById);
            snowballHeaderFindViewById.setVisibility(0);
        }
        return viewOnCreateView;
    }

    @Override // com.disney.wdpro.opp.dine.common.a
    protected int q2() {
        return h.opp_dine_arrival_windows_error_state_fragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.opp.dine.common.a
    /* JADX INFO: renamed from: u2, reason: merged with bridge method [inline-methods] */
    public c p2() {
        this.listener.C();
        throw null;
    }
}
