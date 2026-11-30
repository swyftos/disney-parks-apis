package com.disney.wdpro.shdr.push_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.shdr.push_lib.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class PushSetDialogBinding implements ViewBinding {
    public final Button btnAddTag;
    public final Button btnCheckTag;
    public final Button btnCleanTag;
    public final Button btnDeleteAlias;
    public final Button btnDeleteTag;
    public final Button btnGetAlias;
    public final Button btnGetAlltag;
    public final Button btnSetAlias;
    public final Button btnSetTag;
    public final Button btnSetTime;
    public final EditText etAlias;
    public final EditText etTag;
    public final ScrollView layoutRoot;
    private final ScrollView rootView;
    public final Button setStyle2;
    public final Button setStyle3;
    public final Button setStyleFirst;
    public final Button setStyleSecond;

    private PushSetDialogBinding(ScrollView scrollView, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, Button button7, Button button8, Button button9, Button button10, EditText editText, EditText editText2, ScrollView scrollView2, Button button11, Button button12, Button button13, Button button14) {
        this.rootView = scrollView;
        this.btnAddTag = button;
        this.btnCheckTag = button2;
        this.btnCleanTag = button3;
        this.btnDeleteAlias = button4;
        this.btnDeleteTag = button5;
        this.btnGetAlias = button6;
        this.btnGetAlltag = button7;
        this.btnSetAlias = button8;
        this.btnSetTag = button9;
        this.btnSetTime = button10;
        this.etAlias = editText;
        this.etTag = editText2;
        this.layoutRoot = scrollView2;
        this.setStyle2 = button11;
        this.setStyle3 = button12;
        this.setStyleFirst = button13;
        this.setStyleSecond = button14;
    }

    public static PushSetDialogBinding bind(View view) {
        int i = R.id.btn_add_tag;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.btn_check_tag;
            Button button2 = (Button) ViewBindings.findChildViewById(view, i);
            if (button2 != null) {
                i = R.id.btn_clean_tag;
                Button button3 = (Button) ViewBindings.findChildViewById(view, i);
                if (button3 != null) {
                    i = R.id.btn_delete_alias;
                    Button button4 = (Button) ViewBindings.findChildViewById(view, i);
                    if (button4 != null) {
                        i = R.id.btn_delete_tag;
                        Button button5 = (Button) ViewBindings.findChildViewById(view, i);
                        if (button5 != null) {
                            i = R.id.btn_get_alias;
                            Button button6 = (Button) ViewBindings.findChildViewById(view, i);
                            if (button6 != null) {
                                i = R.id.btn_get_alltag;
                                Button button7 = (Button) ViewBindings.findChildViewById(view, i);
                                if (button7 != null) {
                                    i = R.id.btn_set_alias;
                                    Button button8 = (Button) ViewBindings.findChildViewById(view, i);
                                    if (button8 != null) {
                                        i = R.id.btn_set_tag;
                                        Button button9 = (Button) ViewBindings.findChildViewById(view, i);
                                        if (button9 != null) {
                                            i = R.id.btn_set_time;
                                            Button button10 = (Button) ViewBindings.findChildViewById(view, i);
                                            if (button10 != null) {
                                                i = R.id.et_alias;
                                                EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                                                if (editText != null) {
                                                    i = R.id.et_tag;
                                                    EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                                                    if (editText2 != null) {
                                                        ScrollView scrollView = (ScrollView) view;
                                                        i = R.id.setStyle2;
                                                        Button button11 = (Button) ViewBindings.findChildViewById(view, i);
                                                        if (button11 != null) {
                                                            i = R.id.setStyle3;
                                                            Button button12 = (Button) ViewBindings.findChildViewById(view, i);
                                                            if (button12 != null) {
                                                                i = R.id.set_style_first;
                                                                Button button13 = (Button) ViewBindings.findChildViewById(view, i);
                                                                if (button13 != null) {
                                                                    i = R.id.set_style_second;
                                                                    Button button14 = (Button) ViewBindings.findChildViewById(view, i);
                                                                    if (button14 != null) {
                                                                        return new PushSetDialogBinding(scrollView, button, button2, button3, button4, button5, button6, button7, button8, button9, button10, editText, editText2, scrollView, button11, button12, button13, button14);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PushSetDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PushSetDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.push_set_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }
}
