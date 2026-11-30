package com.onetrust.otpublishers.headless.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class i implements ViewBinding {
    public final RelativeLayout a;
    public final TextView b;
    public final SwitchCompat c;
    public final ImageView d;
    public final ImageView e;
    public final RelativeLayout f;
    public final RecyclerView g;
    public final SearchView h;
    public final TabLayout i;
    public final TextView j;
    public final Button k;
    public final RelativeLayout l;
    public final View m;

    public i(RelativeLayout relativeLayout, TextView textView, SwitchCompat switchCompat, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, RecyclerView recyclerView, SearchView searchView, TabLayout tabLayout, TextView textView2, Button button, RelativeLayout relativeLayout3, View view) {
        this.a = relativeLayout;
        this.b = textView;
        this.c = switchCompat;
        this.d = imageView;
        this.e = imageView2;
        this.f = relativeLayout2;
        this.g = recyclerView;
        this.h = searchView;
        this.i = tabLayout;
        this.j = textView2;
        this.k = button;
        this.l = relativeLayout3;
        this.m = view;
    }

    public final View getRoot() {
        return this.a;
    }
}
