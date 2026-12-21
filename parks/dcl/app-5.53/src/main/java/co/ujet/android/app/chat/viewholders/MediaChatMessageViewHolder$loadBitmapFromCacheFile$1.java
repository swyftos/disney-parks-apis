package co.ujet.android.app.chat.viewholders;

import android.graphics.Bitmap;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.app.chat.AttachmentsAdapter;
import co.ujet.android.app.chat.ChatMediaUtil;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "bitmapList", "Ljava/util/ArrayList;", "Landroid/graphics/Bitmap;", "Lkotlin/collections/ArrayList;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class MediaChatMessageViewHolder$loadBitmapFromCacheFile$1 extends Lambda implements Function1<ArrayList<Bitmap>, Unit> {
    public final /* synthetic */ RelativeLayout a;
    public final /* synthetic */ RecyclerView b;
    public final /* synthetic */ AttachmentsAdapter c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaChatMessageViewHolder$loadBitmapFromCacheFile$1(RelativeLayout relativeLayout, RecyclerView recyclerView, AttachmentsAdapter attachmentsAdapter) {
        super(1);
        this.a = relativeLayout;
        this.b = recyclerView;
        this.c = attachmentsAdapter;
    }

    public final void a(ArrayList arrayList) {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        if (arrayList != null && arrayList.size() == 1) {
            Bitmap bitmap = (Bitmap) arrayList.get(0);
            int width = bitmap != null ? bitmap.getWidth() : 480;
            int height = bitmap != null ? bitmap.getHeight() : 270;
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                ChatMediaUtil.a(recyclerView, width, height);
            }
            AttachmentsAdapter attachmentsAdapter = this.c;
            if (attachmentsAdapter != null) {
                attachmentsAdapter.notifyDataSetChanged();
            }
        }
        AttachmentsAdapter attachmentsAdapter2 = this.c;
        if (attachmentsAdapter2 != null) {
            ArrayList arrayList2 = attachmentsAdapter2.g;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            attachmentsAdapter2.g = arrayList;
            attachmentsAdapter2.notifyDataSetChanged();
        }
        final RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            final AttachmentsAdapter attachmentsAdapter3 = this.c;
            recyclerView2.post(new Runnable() { // from class: co.ujet.android.app.chat.viewholders.MediaChatMessageViewHolder$loadBitmapFromCacheFile$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MediaChatMessageViewHolder$loadBitmapFromCacheFile$1.a(attachmentsAdapter3, recyclerView2);
                }
            });
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ArrayList) obj);
        return Unit.INSTANCE;
    }

    public static final void a(AttachmentsAdapter attachmentsAdapter, RecyclerView recyclerView) {
        if (attachmentsAdapter == null || attachmentsAdapter.b.size() <= 0) {
            return;
        }
        recyclerView.scrollToPosition(attachmentsAdapter.b.size() - 1);
    }
}
