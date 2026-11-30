package com.disney.wdpro.eservices_ui.resort.utils;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAccessibilityUtils;
import com.disney.wdpro.support.widget.b;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/utils/DelegateAdapterUtils;", "", "<init>", "()V", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DelegateAdapterUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001a\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001a\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/utils/DelegateAdapterUtils$Companion;", "", "<init>", "()V", "setTextViewContent", "", "textView", "Landroid/widget/TextView;", "text", "", "setViewContent", "setImageViewImageResourceWithPicasso", "imageView", "Landroid/widget/ImageView;", "url", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDelegateAdapterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegateAdapterUtils.kt\ncom/disney/wdpro/eservices_ui/resort/utils/DelegateAdapterUtils$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void setImageViewImageResourceWithPicasso(@NotNull ImageView imageView, @Nullable String url) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            if (url == null || url.length() == 0) {
                imageView.setImageResource(R.drawable.defaut_avatar_selector);
            } else {
                Picasso.get().load(url).transform(new b()).placeholder(R.drawable.defaut_avatar_selector).into(imageView);
            }
        }

        @JvmStatic
        public final void setTextViewContent(@NotNull TextView textView, @Nullable String text) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            if (text == null || text.length() == 0) {
                textView.setVisibility(8);
            } else {
                textView.setText(text);
                textView.setVisibility(0);
            }
        }

        @JvmStatic
        public final void setViewContent(@NotNull TextView textView, @Nullable String text) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            if (text != null && text.length() != 0) {
                textView.setText(text);
                if (TextUtils.isDigitsOnly(text)) {
                    textView.setContentDescription(CommonAccessibilityUtils.getReadableNumber(text));
                }
                textView.setVisibility(0);
                return;
            }
            Object parent = textView.getParent();
            if (parent == null) {
                textView.setVisibility(8);
            } else if (parent instanceof View) {
                ((View) parent).setVisibility(8);
            } else {
                textView.setVisibility(8);
            }
        }

        private Companion() {
        }
    }

    private DelegateAdapterUtils() {
    }

    @JvmStatic
    public static final void setImageViewImageResourceWithPicasso(@NotNull ImageView imageView, @Nullable String str) {
        INSTANCE.setImageViewImageResourceWithPicasso(imageView, str);
    }

    @JvmStatic
    public static final void setTextViewContent(@NotNull TextView textView, @Nullable String str) {
        INSTANCE.setTextViewContent(textView, str);
    }

    @JvmStatic
    public static final void setViewContent(@NotNull TextView textView, @Nullable String str) {
        INSTANCE.setViewContent(textView, str);
    }
}
