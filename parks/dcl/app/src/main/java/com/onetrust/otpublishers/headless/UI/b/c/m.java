package com.onetrust.otpublishers.headless.UI.b.c;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class m extends Fragment implements com.onetrust.otpublishers.headless.UI.b.a.g.a, View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public Trace _nr_trace;
    public TextView a;
    public Context b;
    public a c;
    public RecyclerView d;
    public com.onetrust.otpublishers.headless.UI.b.b.c e;
    public com.onetrust.otpublishers.headless.UI.b.b.d f;
    public Map<String, String> g = new HashMap();
    public Button h;
    public Button i;
    public com.onetrust.otpublishers.headless.UI.b.a.g j;

    public interface a {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("m");
        try {
            TraceMachine.enterMethod(this._nr_trace, "m#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "m#onCreate", null);
        }
        super.onCreate(bundle);
        this.b = getActivity();
        this.e = com.onetrust.otpublishers.headless.UI.b.b.c.c();
        this.f = com.onetrust.otpublishers.headless.UI.b.b.d.b();
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "m#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "m#onCreateView", null);
        }
        Context context = this.b;
        int i = R$layout.ot_tv_purpose_filter;
        if (new com.onetrust.otpublishers.headless.Internal.b().h(context)) {
            layoutInflater = layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, false);
        this.a = (TextView) viewInflate.findViewById(R$id.ot_tv_filter_title);
        this.d = (RecyclerView) viewInflate.findViewById(R$id.ot_tv_filter_list);
        this.i = (Button) viewInflate.findViewById(R$id.ot_tv_filter_clear);
        this.h = (Button) viewInflate.findViewById(R$id.ot_tv_filter_apply);
        this.a.requestFocus();
        this.h.setOnKeyListener(this);
        this.i.setOnKeyListener(this);
        this.h.setOnFocusChangeListener(this);
        this.i.setOnFocusChangeListener(this);
        String strD = this.e.d();
        com.onetrust.otpublishers.headless.UI.Helper.d.b(false, this.h, this.e.k.y);
        com.onetrust.otpublishers.headless.UI.Helper.d.b(false, this.i, this.e.k.y);
        this.a.setTextColor(Color.parseColor(strD));
        try {
            this.i.setText(this.f.d);
            this.h.setText(this.f.c);
            JSONObject jSONObjectB = this.e.b(this.b);
            if (this.g == null) {
                this.g = new HashMap();
            }
            if (jSONObjectB != null) {
                com.onetrust.otpublishers.headless.UI.Helper.f fVar = new com.onetrust.otpublishers.headless.UI.Helper.f();
                JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("Groups");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                this.j = new com.onetrust.otpublishers.headless.UI.b.a.g(fVar.a(jSONArrayOptJSONArray), this.e.d(), this.g, this);
                this.d.setLayoutManager(new LinearLayoutManager(this.b));
                this.d.setAdapter(this.j);
            }
        } catch (Exception e) {
            OTLogger.a(6, "TVVendorListFilter", "error while populating VL fields" + e.getMessage());
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (view.getId() == R$id.ot_tv_filter_clear) {
            com.onetrust.otpublishers.headless.UI.Helper.d.b(z, this.i, this.e.k.y);
        }
        if (view.getId() == R$id.ot_tv_filter_apply) {
            com.onetrust.otpublishers.headless.UI.Helper.d.b(z, this.h, this.e.k.y);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (view.getId() == R$id.ot_tv_filter_clear && com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.b.a.g gVar = this.j;
            HashMap map = new HashMap();
            gVar.getClass();
            gVar.d = new HashMap(map);
            this.j.notifyDataSetChanged();
            this.g = new HashMap();
        }
        if (view.getId() == R$id.ot_tv_filter_apply && com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) == 21) {
            a aVar = this.c;
            Map<String, String> map2 = this.g;
            n nVar = (n) aVar;
            nVar.getClass();
            nVar.n = !map2.isEmpty();
            nVar.m = map2;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = nVar.g.g;
            if (map2.isEmpty()) {
                nVar.E.getDrawable().setTint(Color.parseColor(cVar.b));
            } else {
                nVar.E.getDrawable().setTint(Color.parseColor(cVar.b()));
            }
            nVar.p.e = !map2.isEmpty();
            com.onetrust.otpublishers.headless.UI.b.a.j jVar = nVar.p;
            jVar.f = map2;
            jVar.b();
            com.onetrust.otpublishers.headless.UI.b.a.j jVar2 = nVar.p;
            jVar2.g = 0;
            jVar2.notifyDataSetChanged();
            try {
                nVar.d();
            } catch (JSONException e) {
                OTLogger.a(6, "TVVendorList", "error while setting first vendor detail,err " + e.toString());
            }
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            ((n) this.c).a(23);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
