package com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.a.b;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.support.widget.Loader;
import vk.g;

/* JADX INFO: loaded from: classes32.dex */
public class a<T extends b> implements c<C0030a, T> {
    public static final int VIEW_TYPE = 10005;
    private final int layout;
    private final boolean showLoadingSeparator;

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.a$a, reason: collision with other inner class name */
    public class C0030a extends com.disney.wdpro.android.mdx.views.anim.a {
        private final Loader loader;
        private final View separator;

        public C0030a(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.loader = ((RecyclerView.g0) this).itemView.findViewById(g.fp_loader_loading_message);
            this.separator = ((RecyclerView.g0) this).itemView.findViewById(g.loading_separator);
        }
    }

    public static class b implements com.disney.wdpro.commons.adapter.g {
        protected boolean showLoading = true;
        protected String loadingText = null;

        public void a(String str) {
            this.loadingText = str;
        }

        public int getViewType() {
            return a.VIEW_TYPE;
        }
    }

    public a(boolean z, int i) {
        this.showLoadingSeparator = z;
        this.layout = i;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0030a c0030a, T t) {
        c0030a.setAnimate(true);
        c0030a.loader.setVisibility(t.showLoading ? 0 : 8);
        c0030a.loader.setMessage(t.loadingText);
        if (this.showLoadingSeparator) {
            c0030a.separator.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0030a onCreateViewHolder(ViewGroup viewGroup) {
        return new C0030a(viewGroup, this.layout);
    }
}
