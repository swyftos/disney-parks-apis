package os;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.views.GlueTextView;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class a<T extends com.disney.wdpro.commons.adapter.g> implements com.disney.wdpro.commons.adapter.c<C0109a, T> {
    protected Context context;

    /* JADX INFO: renamed from: os.a$a, reason: collision with other inner class name */
    public static class C0109a extends RecyclerView.f0 {
        protected GlueTextView messageSubtitle;
        protected GlueTextView messageTitle;

        C0109a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.item_park_hours_messages, viewGroup, false));
            this.messageTitle = ((RecyclerView.f0) this).itemView.findViewById(j2.park_hours_message_title);
            this.messageSubtitle = ((RecyclerView.f0) this).itemView.findViewById(j2.park_hours_message_subtitle);
        }
    }

    protected a(Context context) {
        this.context = context;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0109a onCreateViewHolder(ViewGroup viewGroup) {
        return new C0109a(viewGroup);
    }
}
