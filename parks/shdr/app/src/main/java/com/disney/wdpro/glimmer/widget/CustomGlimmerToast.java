package com.disney.wdpro.glimmer.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.Toast;
import com.disney.wdpro.glimmer.databinding.ViewGlimmerToastBinding;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CustomGlimmerToast {
    private final Context context;
    private final int duration;
    private final String text;
    private Toast toast;

    public static final class Builder {
        private final Context context;
        private int duration;
        private String text;

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.text = "";
            this.duration = 3000;
        }

        public final CustomGlimmerToast build() {
            return new CustomGlimmerToast(this.context, this.text, this.duration, null);
        }

        public final Builder setText(String str) {
            if (str != null && str.length() != 0) {
                this.text = str;
            }
            return this;
        }
    }

    private CustomGlimmerToast(Context context, String str, int i) {
        this.context = context;
        this.text = str;
        this.duration = i;
    }

    public /* synthetic */ CustomGlimmerToast(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, i);
    }

    public final void show() {
        ViewGlimmerToastBinding viewGlimmerToastBindingInflate = ViewGlimmerToastBinding.inflate(LayoutInflater.from(this.context));
        Intrinsics.checkNotNullExpressionValue(viewGlimmerToastBindingInflate, "inflate(...)");
        viewGlimmerToastBindingInflate.toastText.setText(this.text);
        Toast toastMakeText = Toast.makeText(this.context, "", this.duration);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewGlimmerToastBindingInflate.getRoot());
        this.toast = toastMakeText;
        toastMakeText.show();
    }
}
