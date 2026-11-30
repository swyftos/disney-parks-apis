package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.view.NoticeBar2;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceOnePlatformListNoticeBarBinding implements a {
    public final NoticeBar2 noticeBar;
    private final NoticeBar2 rootView;

    private CommerceOnePlatformListNoticeBarBinding(NoticeBar2 noticeBar2, NoticeBar2 noticeBar3) {
        this.rootView = noticeBar2;
        this.noticeBar = noticeBar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CommerceOnePlatformListNoticeBarBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        NoticeBar2 noticeBar2 = (NoticeBar2) view;
        return new CommerceOnePlatformListNoticeBarBinding(noticeBar2, noticeBar2);
    }

    public static CommerceOnePlatformListNoticeBarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceOnePlatformListNoticeBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_one_platform_list_notice_bar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public NoticeBar2 getRoot() {
        return this.rootView;
    }
}
