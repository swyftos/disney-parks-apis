package co.ujet.android.app.chat.viewholders;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.internal.Configuration;
import co.ujet.android.ui.R;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/app/chat/viewholders/BaseChatMessageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public abstract class BaseChatMessageViewHolder extends RecyclerView.ViewHolder {
    public final ChatAdapterInteractor a;
    public final Configuration b;
    public final Map c;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/BaseChatMessageViewHolder$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static View a(Activity activity, ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            View viewInflate = activity.getLayoutInflater().inflate(i, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "activity.layoutInflater.…youtResId, parent, false)");
            return viewInflate;
        }

        public static View a(Context context, ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            View viewInflate = LayoutInflater.from(context).inflate(i, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(layoutResId, parent, false)");
            return viewInflate;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.a = chatAdapterInteractor;
        this.b = Configuration.Companion.a();
        this.c = MapsKt.mapOf(new Pair[]{TuplesKt.to(Integer.valueOf(R.dimen.ujet_chat_message_avatar_size_half), Integer.valueOf(view.getContext().getResources().getDimensionPixelSize(R.dimen.ujet_chat_message_avatar_size_half))), TuplesKt.to(Integer.valueOf(R.dimen.ujet_chat_message_padding), Integer.valueOf(view.getContext().getResources().getDimensionPixelSize(R.dimen.ujet_chat_message_padding))), TuplesKt.to(Integer.valueOf(R.dimen.ujet_chat_corner_radius), Integer.valueOf(view.getContext().getResources().getDimensionPixelSize(R.dimen.ujet_chat_corner_radius)))});
    }

    public final int a(int i) {
        Integer num = (Integer) this.c.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Configuration getB() {
        return this.b;
    }
}
