package com.disney.wdpro.reservations_linking_ui.fragment;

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
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import java.util.Arrays;

/* JADX INFO: loaded from: classes26.dex */
@Instrumented
public class d extends androidx.fragment.app.l implements TraceFieldInterface {
    public static final String ITEMS = "items";
    public static final String ITEMS_LIST = "items";
    public static final String TITLE = "title";
    public static final String TITLE_TEXT = "titleText";
    public Trace _nr_trace;
    private b adapter;
    private View customAlertView;
    private ListView listView;
    private c listener;
    private TextView textTitle;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (d.this.listener != null) {
                d.this.listener.a(adapterView, view, i, j);
            }
            d.this.getDialog().dismiss();
        }
    }

    public static class b extends ArrayAdapter<String> {
        private Context context;
        private String[] items;
        private int layoutResourceId;

        static class a {
            TextView text;

            a() {
            }
        }

        public b(Context context, int i, String[] strArr) {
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
            a aVar;
            if (view == null) {
                view = LayoutInflater.from(this.context).inflate(this.layoutResourceId, viewGroup, false);
                aVar = new a();
                aVar.text = (TextView) view.findViewById(s60.e.textItem);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            aVar.text.setText(this.items[i]);
            return view;
        }
    }

    public interface c {
        void a(AdapterView<?> adapterView, View view, int i, long j);
    }

    private static d j0(String str, String[] strArr, c cVar) {
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString(TITLE_TEXT, str);
        }
        if (strArr != null) {
            bundle.putStringArray("items", strArr);
        }
        d dVar = new d();
        dVar.setArguments(bundle);
        dVar.l0(cVar);
        return dVar;
    }

    public static d k0(String str, String[] strArr, c cVar) {
        return j0(str, strArr, cVar);
    }

    public void l0(c cVar) {
        this.listener = cVar;
    }

    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        Bundle arguments = getArguments();
        int i = arguments.getInt(TITLE);
        String string = arguments.getString(TITLE_TEXT);
        String[] stringArray = arguments.getStringArray("items");
        View viewInflate = getActivity().getLayoutInflater().inflate(s60.g.custom_alert_dialog_list, (ViewGroup) null);
        this.customAlertView = viewInflate;
        builder.setView(viewInflate);
        this.textTitle = (TextView) this.customAlertView.findViewById(s60.e.textTitleList);
        this.listView = (ListView) this.customAlertView.findViewById(s60.e.elements);
        b bVar = new b(getActivity(), s60.g.custom_alert_dialog_list_item, stringArray);
        this.adapter = bVar;
        this.listView.setAdapter((ListAdapter) bVar);
        this.listView.setChoiceMode(1);
        this.listView.setOnItemClickListener(new a());
        if (i > 0) {
            this.textTitle.setText(i);
        } else {
            this.textTitle.setText(string);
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
