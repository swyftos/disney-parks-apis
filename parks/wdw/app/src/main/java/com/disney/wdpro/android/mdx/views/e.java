package com.disney.wdpro.android.mdx.views;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import java.util.Arrays;
import vk.g;
import vk.i;

/* JADX INFO: loaded from: classes33.dex */
@Instrumented
public class e extends l implements TraceFieldInterface {
    public static final String ITEMS = "items";
    public static final String ITEMS_LIST = "items";
    public static final String TITLE = "title";
    public static final String TITLE_TEXT = "titleText";
    public Trace _nr_trace;
    private b listener;

    public static class a extends ArrayAdapter<String> {
        private Context context;
        private String[] items;
        private int layoutResourceId;

        /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.views.e$a$a, reason: collision with other inner class name */
        static class C0014a {
            private TextView text;

            C0014a() {
            }
        }

        public a(Context context, int i, String[] strArr) {
            super(context, i, Arrays.asList(strArr));
            this.context = context;
            this.layoutResourceId = i;
            this.items = (String[]) strArr.clone();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public int getCount() {
            String[] strArr = this.items;
            if (strArr == null) {
                return 0;
            }
            return strArr.length;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            C0014a c0014a;
            if (view == null) {
                view = LayoutInflater.from(this.context).inflate(this.layoutResourceId, viewGroup, false);
                c0014a = new C0014a();
                c0014a.text = (TextView) view.findViewById(g.textItem);
                view.setTag(c0014a);
            } else {
                c0014a = (C0014a) view.getTag();
            }
            c0014a.text.setText(this.items[i]);
            return view;
        }
    }

    public interface b {
        void a(AdapterView<?> adapterView, View view, int i, long j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(AdapterView adapterView, View view, int i, long j) {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.a(adapterView, view, i, j);
        }
        getDialog().dismiss();
    }

    private static e k0(String str, String[] strArr, b bVar) {
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("titleText", str);
        }
        if (strArr != null) {
            bundle.putStringArray("items", strArr);
        }
        e eVar = new e();
        eVar.setArguments(bundle);
        eVar.m0(bVar);
        return eVar;
    }

    public static e l0(String str, String[] strArr, b bVar) {
        return k0(str, strArr, bVar);
    }

    public void m0(b bVar) {
        this.listener = bVar;
    }

    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt("title");
            String string = arguments.getString("titleText");
            String[] stringArray = arguments.getStringArray("items");
            r rVarRequireActivity = requireActivity();
            if (rVarRequireActivity != null) {
                View viewInflate = rVarRequireActivity.getLayoutInflater().inflate(i.custom_alert_dialog_list, (ViewGroup) null);
                builder.setView(viewInflate);
                TextView textView = (TextView) viewInflate.findViewById(g.textTitleList);
                ListView listView = (ListView) viewInflate.findViewById(g.elements);
                listView.setAdapter((ListAdapter) new a(requireActivity(), i.custom_alert_dialog_list_item, stringArray));
                listView.setChoiceMode(1);
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.disney.wdpro.android.mdx.views.d
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                        this.a.j0(adapterView, view, i2, j);
                    }
                });
                if (i > 0) {
                    textView.setText(i);
                } else {
                    textView.setText(string);
                }
            }
        }
        return builder.create();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
