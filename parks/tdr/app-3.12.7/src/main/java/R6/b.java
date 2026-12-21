package R6;

import Ka.r;
import Ka.s;
import R6.l;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.fastadapter.R$id;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: FastAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\u0003\b\u0017\u0018\u0000 \u0089\u0001*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00020\u00020\u0005:\u0002MQB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000e2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%J-\u0010$\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0016¢\u0006\u0004\b$\u0010)J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b,\u0010+J\u0017\u0010-\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b-\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b5\u00104J\u0019\u00106\u001a\u0004\u0018\u00018\u00002\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b2\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000eH\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010;J\u000f\u0010C\u001a\u00020\nH\u0004¢\u0006\u0004\bC\u0010\u0007J\u000f\u0010D\u001a\u00020\nH\u0016¢\u0006\u0004\bD\u0010\u0007J\u001f\u0010F\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000eH\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000eH\u0016¢\u0006\u0004\bH\u0010GJ+\u0010J\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000e2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010'H\u0017¢\u0006\u0004\bJ\u0010KR \u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR,\u0010W\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160P8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR \u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010\u000bR&\u0010b\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000_\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR*\u0010h\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030d\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000e0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\"\u0010o\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010s\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010j\u001a\u0004\bq\u0010l\"\u0004\br\u0010nR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vRX\u0010\u0081\u0001\u001a6\u0012\u0006\u0012\u0004\u0018\u00010y\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020.\u0018\u00010xj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`z8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001RZ\u0010\u0084\u0001\u001a6\u0012\u0006\u0012\u0004\u0018\u00010y\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020.\u0018\u00010xj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`z8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b\u0010\u0010|\u001a\u0005\b\u0082\u0001\u0010~\"\u0006\b\u0083\u0001\u0010\u0080\u0001RY\u0010\u0088\u0001\u001a5\u0012\u0004\u0012\u00020y\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020.\u0018\u00010xj\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\bC\u0010|\u001a\u0005\b\u0086\u0001\u0010~\"\u0006\b\u0087\u0001\u0010\u0080\u0001RY\u0010\u008b\u0001\u001a5\u0012\u0004\u0012\u00020y\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020.\u0018\u00010xj\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b8\u0010|\u001a\u0005\b\u0089\u0001\u0010~\"\u0006\b\u008a\u0001\u0010\u0080\u0001Rd\u0010\u0095\u0001\u001a=\u0012\u0004\u0012\u00020y\u0012\u0005\u0012\u00030\u008d\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020.\u0018\u00010\u008c\u0001j\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R0\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0096\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R)\u0010¤\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001c\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R+\u0010©\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000¥\u00018\u0016X\u0096\u0004¢\u0006\u0015\n\u0005\b6\u0010¦\u0001\u0012\u0005\b¨\u0001\u0010\u0007\u001a\u0005\b\r\u0010§\u0001R%\u0010®\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000ª\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bS\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R&\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000¯\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001R\"\u0010µ\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000_0^8F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010´\u0001R(\u0010¹\u0001\u001a\u00020.2\u0007\u0010¶\u0001\u001a\u00020.8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b·\u0001\u0010l\"\u0005\b¸\u0001\u0010nR!\u0010¼\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000e0º\u00018F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010»\u0001¨\u0006½\u0001"}, d2 = {"LR6/b;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "Landroidx/recyclerview/widget/RecyclerView$h;", "<init>", "()V", "LR6/c;", "adapter", "Lza/G;", "I", "(LR6/c;)V", "A", "", "index", "k", "(ILR6/c;)LR6/b;", "item", "K", "(LR6/l;)V", "type", "LR6/n;", "J", "(ILR6/n;)V", "y", "(I)LR6/n;", "holder", "p", "(Landroidx/recyclerview/widget/RecyclerView$F;)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "onViewRecycled", "(Landroidx/recyclerview/widget/RecyclerView$F;)V", "onViewDetachedFromWindow", "onViewAttachedToWindow", "", "onFailedToRecycleView", "(Landroidx/recyclerview/widget/RecyclerView$F;)Z", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "q", "(I)LR6/l;", "m", "(I)LR6/c;", "getItemViewType", "(I)I", "", "getItemId", "(I)J", "getItemCount", "()I", "order", "x", "l", "D", "itemCount", "G", "(II)V", "H", "payload", "E", "(IILjava/lang/Object;)V", "Ljava/util/ArrayList;", "a", "Ljava/util/ArrayList;", "adapters", "LR6/o;", "b", "LR6/o;", "r", "()LR6/o;", "setItemVHFactoryCache", "(LR6/o;)V", "itemVHFactoryCache", "Landroid/util/SparseArray;", "c", "Landroid/util/SparseArray;", "adapterSizes", "d", "globalSize", "", "LU6/c;", "e", "Ljava/util/List;", "_eventHooks", "LS/a;", "Ljava/lang/Class;", "LR6/d;", "f", "LS/a;", "extensionsCache", "g", "Z", "getLegacyBindViewMode", "()Z", "setLegacyBindViewMode", "(Z)V", "legacyBindViewMode", "h", "getAttachDefaultListeners", "setAttachDefaultListeners", "attachDefaultListeners", "LR6/p;", "i", "LR6/p;", "logger", "Lkotlin/Function4;", "Landroid/view/View;", "Lcom/mikepenz/fastadapter/ClickListener;", "j", "LKa/r;", "u", "()LKa/r;", "setOnPreClickListener", "(LKa/r;)V", "onPreClickListener", "s", "setOnClickListener", "onClickListener", "Lcom/mikepenz/fastadapter/LongClickListener;", "v", "setOnPreLongClickListener", "onPreLongClickListener", "t", "setOnLongClickListener", "onLongClickListener", "Lkotlin/Function5;", "Landroid/view/MotionEvent;", "Lcom/mikepenz/fastadapter/listeners/TouchListener;", "n", "LKa/s;", "w", "()LKa/s;", "setOnTouchListener", "(LKa/s;)V", "onTouchListener", "LU6/g;", "o", "LU6/g;", "getOnCreateViewHolderListener", "()LU6/g;", "setOnCreateViewHolderListener", "(LU6/g;)V", "onCreateViewHolderListener", "LU6/e;", "LU6/e;", "getOnBindViewHolderListener", "()LU6/e;", "setOnBindViewHolderListener", "(LU6/e;)V", "onBindViewHolderListener", "LU6/a;", "LU6/a;", "()LU6/a;", "getViewClickListener$annotations", "viewClickListener", "LU6/d;", "LU6/d;", "B", "()LU6/d;", "viewLongClickListener", "LU6/i;", "LU6/i;", "C", "()LU6/i;", "viewTouchListener", "()Ljava/util/List;", "eventHooks", "value", "z", "setVerboseLoggingEnabled", "verboseLoggingEnabled", "", "()Ljava/util/Collection;", "extensions", "fastadapter"}, k = 1, mv = {1, 4, 2})
public class b<Item extends l<? extends RecyclerView.F>> extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int globalSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<U6.c<? extends Item>> _eventHooks;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean legacyBindViewMode;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private r<? super View, ? super R6.c<Item>, ? super Item, ? super Integer, Boolean> onPreClickListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private r<? super View, ? super R6.c<Item>, ? super Item, ? super Integer, Boolean> onClickListener;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private r<? super View, ? super R6.c<Item>, ? super Item, ? super Integer, Boolean> onPreLongClickListener;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private r<? super View, ? super R6.c<Item>, ? super Item, ? super Integer, Boolean> onLongClickListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private s<? super View, ? super MotionEvent, ? super R6.c<Item>, ? super Item, ? super Integer, Boolean> onTouchListener;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<R6.c<Item>> adapters = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private o<n<?>> itemVHFactoryCache = new V6.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<R6.c<Item>> adapterSizes = new SparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final S.a<Class<?>, R6.d<Item>> extensionsCache = new S.a<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean attachDefaultListeners = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p logger = new p("FastAdapter");

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private U6.g<Item> onCreateViewHolderListener = new U6.h();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private U6.e onBindViewHolderListener = new U6.f();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final U6.a<Item> viewClickListener = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final U6.d<Item> viewLongClickListener = new d();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final U6.i<Item> viewTouchListener = new e();

    /* JADX INFO: renamed from: R6.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastAdapter.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0006\b\u0001\u0012\u00020\u000b0\nj\u0002`\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0010\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0006\b\u0001\u0012\u00020\u000b0\nj\u0002`\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0017\u001a\u0004\u0018\u00018\u0001\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0006\b\u0001\u0012\u00020\u000b0\nj\u0002`\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u0019\u001a\u0004\u0018\u00018\u0001\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0006\b\u0001\u0012\u00020\u000b0\nj\u0002`\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"LR6/b$a;", "", "<init>", "()V", "Landroid/util/SparseArray;", "sparseArray", "", "key", "b", "(Landroid/util/SparseArray;I)I", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LR6/c;", "adapter", "LR6/b;", "f", "(LR6/c;)LR6/b;", "holder", "c", "(Landroidx/recyclerview/widget/RecyclerView$F;)LR6/b;", "position", "d", "(Landroidx/recyclerview/widget/RecyclerView$F;I)LR6/l;", "e", "(Landroidx/recyclerview/widget/RecyclerView$F;)LR6/l;", "", "TAG", "Ljava/lang/String;", "fastadapter"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(SparseArray<?> sparseArray, int key) {
            int iIndexOfKey = sparseArray.indexOfKey(key);
            return iIndexOfKey < 0 ? (~iIndexOfKey) - 1 : iIndexOfKey;
        }

        public final <Item extends l<? extends RecyclerView.F>> b<Item> c(RecyclerView.F holder) {
            View view;
            Object tag = (holder == null || (view = holder.itemView) == null) ? null : view.getTag(R$id.fastadapter_item_adapter);
            return (b) (tag instanceof b ? tag : null);
        }

        public final <Item extends l<? extends RecyclerView.F>> Item d(RecyclerView.F holder, int position) {
            b<Item> bVarC = c(holder);
            if (bVarC != null) {
                return (Item) bVarC.q(position);
            }
            return null;
        }

        public final <Item extends l<? extends RecyclerView.F>> Item e(RecyclerView.F holder) {
            View view;
            Object tag = (holder == null || (view = holder.itemView) == null) ? null : view.getTag(R$id.fastadapter_item);
            return (Item) (tag instanceof l ? tag : null);
        }

        public final <Item extends l<? extends RecyclerView.F>> b<Item> f(R6.c<Item> adapter) {
            C4448t.f(adapter, "adapter");
            b<Item> bVar = new b<>();
            bVar.k(0, adapter);
            return bVar;
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }
    }

    /* JADX INFO: renamed from: R6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FastAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\u00020\u0002J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LR6/b$b;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "item", "", "", "payloads", "Lza/G;", "f", "(LR6/l;Ljava/util/List;)V", "i", "(LR6/l;)V", "e", "g", "", "h", "(LR6/l;)Z", "fastadapter"}, k = 1, mv = {1, 4, 2})
    public static abstract class AbstractC0111b<Item extends l<? extends RecyclerView.F>> extends RecyclerView.F {
        public void e(Item item) {
            C4448t.f(item, "item");
        }

        public abstract void f(Item item, List<? extends Object> payloads);

        public void g(Item item) {
            C4448t.f(item, "item");
        }

        public boolean h(Item item) {
            C4448t.f(item, "item");
            return false;
        }

        public abstract void i(Item item);
    }

    /* JADX INFO: compiled from: FastAdapter.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J5\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"R6/b$c", "LU6/a;", "Landroid/view/View;", "v", "", "position", "LR6/b;", "fastAdapter", "item", "Lza/G;", "c", "(Landroid/view/View;ILR6/b;LR6/l;)V", "fastadapter"}, k = 1, mv = {1, 4, 2})
    public static final class c extends U6.a<Item> {
        c() {
        }

        @Override // U6.a
        public void c(View v10, int position, b<Item> fastAdapter, Item item) {
            R6.c<Item> cVarM;
            r<View, R6.c<Item>, Item, Integer, Boolean> rVarS;
            r<View, R6.c<Item>, Item, Integer, Boolean> rVarB;
            r<View, R6.c<Item>, Item, Integer, Boolean> rVarA;
            C4448t.f(v10, "v");
            C4448t.f(fastAdapter, "fastAdapter");
            C4448t.f(item, "item");
            if (item.getIsEnabled() && (cVarM = fastAdapter.m(position)) != null) {
                boolean z10 = item instanceof h;
                h hVar = (h) (!z10 ? null : item);
                if (hVar == null || (rVarA = hVar.a()) == null || !rVarA.invoke(v10, cVarM, item, Integer.valueOf(position)).booleanValue()) {
                    r<View, R6.c<Item>, Item, Integer, Boolean> rVarU = fastAdapter.u();
                    if (rVarU == null || !rVarU.invoke(v10, cVarM, item, Integer.valueOf(position)).booleanValue()) {
                        Iterator it = ((b) fastAdapter).extensionsCache.values().iterator();
                        while (it.hasNext()) {
                            if (((R6.d) it.next()).b(v10, position, fastAdapter, item)) {
                                return;
                            }
                        }
                        h hVar2 = (h) (z10 ? item : null);
                        if ((hVar2 == null || (rVarB = hVar2.b()) == null || !rVarB.invoke(v10, cVarM, item, Integer.valueOf(position)).booleanValue()) && (rVarS = fastAdapter.s()) != null) {
                            rVarS.invoke(v10, cVarM, item, Integer.valueOf(position)).booleanValue();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: FastAdapter.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J5\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"R6/b$d", "LU6/d;", "Landroid/view/View;", "v", "", "position", "LR6/b;", "fastAdapter", "item", "", "c", "(Landroid/view/View;ILR6/b;LR6/l;)Z", "fastadapter"}, k = 1, mv = {1, 4, 2})
    public static final class d extends U6.d<Item> {
        d() {
        }

        @Override // U6.d
        public boolean c(View v10, int position, b<Item> fastAdapter, Item item) {
            R6.c<Item> cVarM;
            C4448t.f(v10, "v");
            C4448t.f(fastAdapter, "fastAdapter");
            C4448t.f(item, "item");
            if (item.getIsEnabled() && (cVarM = fastAdapter.m(position)) != null) {
                r<View, R6.c<Item>, Item, Integer, Boolean> rVarV = fastAdapter.v();
                if (rVarV != null && rVarV.invoke(v10, cVarM, item, Integer.valueOf(position)).booleanValue()) {
                    return true;
                }
                Iterator it = ((b) fastAdapter).extensionsCache.values().iterator();
                while (it.hasNext()) {
                    if (((R6.d) it.next()).g(v10, position, fastAdapter, item)) {
                        return true;
                    }
                }
                r<View, R6.c<Item>, Item, Integer, Boolean> rVarT = fastAdapter.t();
                if (rVarT != null && rVarT.invoke(v10, cVarM, item, Integer.valueOf(position)).booleanValue()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: FastAdapter.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J=\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"R6/b$e", "LU6/i;", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", "event", "", "position", "LR6/b;", "fastAdapter", "item", "", "c", "(Landroid/view/View;Landroid/view/MotionEvent;ILR6/b;LR6/l;)Z", "fastadapter"}, k = 1, mv = {1, 4, 2})
    public static final class e extends U6.i<Item> {
        e() {
        }

        @Override // U6.i
        public boolean c(View v10, MotionEvent event, int position, b<Item> fastAdapter, Item item) {
            R6.c<Item> cVarM;
            s<View, MotionEvent, R6.c<Item>, Item, Integer, Boolean> sVarW;
            C4448t.f(v10, "v");
            C4448t.f(event, "event");
            C4448t.f(fastAdapter, "fastAdapter");
            C4448t.f(item, "item");
            Iterator it = ((b) fastAdapter).extensionsCache.values().iterator();
            while (it.hasNext()) {
                View view = v10;
                MotionEvent motionEvent = event;
                int i10 = position;
                b<Item> bVar = fastAdapter;
                Item item2 = item;
                if (((R6.d) it.next()).i(view, motionEvent, i10, bVar, item2)) {
                    return true;
                }
                v10 = view;
                event = motionEvent;
                position = i10;
                fastAdapter = bVar;
                item = item2;
            }
            int i11 = position;
            b<Item> bVar2 = fastAdapter;
            return (bVar2.w() == null || (cVarM = bVar2.m(i11)) == null || (sVarW = bVar2.w()) == null || !sVarW.invoke(v10, event, cVarM, item, Integer.valueOf(i11)).booleanValue()) ? false : true;
        }
    }

    public b() {
        setHasStableIds(true);
    }

    public static /* synthetic */ void F(b bVar, int i10, int i11, Object obj, int i12, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyAdapterItemRangeChanged");
        }
        if ((i12 & 4) != 0) {
            obj = null;
        }
        bVar.E(i10, i11, obj);
    }

    private final void I(R6.c<Item> adapter) {
        adapter.c(this);
        int i10 = 0;
        for (Object obj : this.adapters) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C4423q.u();
            }
            ((R6.c) obj).a(i10);
            i10 = i11;
        }
        l();
    }

    public U6.a<Item> A() {
        return this.viewClickListener;
    }

    public U6.d<Item> B() {
        return this.viewLongClickListener;
    }

    public U6.i<Item> C() {
        return this.viewTouchListener;
    }

    public void D() {
        Iterator<R6.d<Item>> it = this.extensionsCache.values().iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        l();
        notifyDataSetChanged();
    }

    public void E(int position, int itemCount, Object payload) {
        Iterator<R6.d<Item>> it = this.extensionsCache.values().iterator();
        while (it.hasNext()) {
            it.next().f(position, itemCount, payload);
        }
        if (payload == null) {
            notifyItemRangeChanged(position, itemCount);
        } else {
            notifyItemRangeChanged(position, itemCount, payload);
        }
    }

    public void G(int position, int itemCount) {
        Iterator<R6.d<Item>> it = this.extensionsCache.values().iterator();
        while (it.hasNext()) {
            it.next().a(position, itemCount);
        }
        l();
        notifyItemRangeInserted(position, itemCount);
    }

    public void H(int position, int itemCount) {
        Iterator<R6.d<Item>> it = this.extensionsCache.values().iterator();
        while (it.hasNext()) {
            it.next().h(position, itemCount);
        }
        l();
        notifyItemRangeRemoved(position, itemCount);
    }

    public final void J(int type, n<?> item) {
        C4448t.f(item, "item");
        r().a(type, item);
    }

    public final void K(Item item) {
        C4448t.f(item, "item");
        if (item instanceof n) {
            J(item.getType(), (n) item);
            return;
        }
        n<?> nVarD = item.d();
        if (nVarD != null) {
            J(item.getType(), nVarD);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount, reason: from getter */
    public int getGlobalSize() {
        return this.globalSize;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long getItemId(int position) {
        l lVarQ = q(position);
        return lVarQ != null ? lVarQ.getIdentifier() : super.getItemId(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int position) {
        l lVarQ = q(position);
        if (lVarQ == null) {
            return super.getItemViewType(position);
        }
        if (!r().b(lVarQ.getType())) {
            K(lVarQ);
        }
        return lVarQ.getType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <A extends R6.c<Item>> b<Item> k(int index, A adapter) {
        C4448t.f(adapter, "adapter");
        this.adapters.add(index, adapter);
        I(adapter);
        return this;
    }

    protected final void l() {
        this.adapterSizes.clear();
        int iB = 0;
        for (R6.c<Item> cVar : this.adapters) {
            if (cVar.b() > 0) {
                this.adapterSizes.append(iB, cVar);
                iB += cVar.b();
            }
        }
        if (iB == 0 && this.adapters.size() > 0) {
            this.adapterSizes.append(0, this.adapters.get(0));
        }
        this.globalSize = iB;
    }

    public R6.c<Item> m(int position) {
        if (position < 0 || position >= this.globalSize) {
            return null;
        }
        this.logger.b("getAdapter");
        SparseArray<R6.c<Item>> sparseArray = this.adapterSizes;
        return sparseArray.valueAt(INSTANCE.b(sparseArray, position));
    }

    public final List<U6.c<? extends Item>> n() {
        List<U6.c<? extends Item>> list = this._eventHooks;
        if (list != null) {
            return list;
        }
        LinkedList linkedList = new LinkedList();
        this._eventHooks = linkedList;
        return linkedList;
    }

    public final Collection<R6.d<Item>> o() {
        Collection<R6.d<Item>> collectionValues = this.extensionsCache.values();
        C4448t.e(collectionValues, "extensionsCache.values");
        return collectionValues;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C4448t.f(recyclerView, "recyclerView");
        this.logger.b("onAttachedToRecyclerView");
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C4448t.f(holder, "holder");
        if (this.legacyBindViewMode) {
            if (z()) {
                Log.v("FastAdapter", "onBindViewHolderLegacy: " + position + "/" + holder.getItemViewType() + " isLegacy: true");
            }
            holder.itemView.setTag(R$id.fastadapter_item_adapter, this);
            U6.e eVar = this.onBindViewHolderListener;
            List<? extends Object> list = Collections.EMPTY_LIST;
            C4448t.e(list, "Collections.emptyList()");
            eVar.a(holder, position, list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        this.logger.b("onCreateViewHolder: " + viewType);
        n<?> nVarY = y(viewType);
        RecyclerView.F fA = this.onCreateViewHolderListener.a(this, parent, viewType, nVarY);
        fA.itemView.setTag(R$id.fastadapter_item_adapter, this);
        if (this.attachDefaultListeners) {
            U6.a<Item> aVarA = A();
            View view = fA.itemView;
            C4448t.e(view, "holder.itemView");
            V6.f.a(aVarA, fA, view);
            U6.d<Item> dVarB = B();
            View view2 = fA.itemView;
            C4448t.e(view2, "holder.itemView");
            V6.f.a(dVarB, fA, view2);
            U6.i<Item> iVarC = C();
            View view3 = fA.itemView;
            C4448t.e(view3, "holder.itemView");
            V6.f.a(iVarC, fA, view3);
        }
        return this.onCreateViewHolderListener.b(this, fA, nVarY);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C4448t.f(recyclerView, "recyclerView");
        this.logger.b("onDetachedFromRecyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public boolean onFailedToRecycleView(RecyclerView.F holder) {
        C4448t.f(holder, "holder");
        this.logger.b("onFailedToRecycleView: " + holder.getItemViewType());
        return this.onBindViewHolderListener.b(holder, holder.getAdapterPosition()) || super.onFailedToRecycleView(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onViewAttachedToWindow(RecyclerView.F holder) {
        C4448t.f(holder, "holder");
        this.logger.b("onViewAttachedToWindow: " + holder.getItemViewType());
        super.onViewAttachedToWindow(holder);
        this.onBindViewHolderListener.e(holder, holder.getAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onViewDetachedFromWindow(RecyclerView.F holder) {
        C4448t.f(holder, "holder");
        this.logger.b("onViewDetachedFromWindow: " + holder.getItemViewType());
        super.onViewDetachedFromWindow(holder);
        this.onBindViewHolderListener.d(holder, holder.getAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onViewRecycled(RecyclerView.F holder) {
        C4448t.f(holder, "holder");
        this.logger.b("onViewRecycled: " + holder.getItemViewType());
        super.onViewRecycled(holder);
        this.onBindViewHolderListener.c(holder, holder.getAdapterPosition());
    }

    public int p(RecyclerView.F holder) {
        C4448t.f(holder, "holder");
        return holder.getAdapterPosition();
    }

    public Item q(int position) {
        if (position < 0 || position >= this.globalSize) {
            return null;
        }
        int iB = INSTANCE.b(this.adapterSizes, position);
        return (Item) this.adapterSizes.valueAt(iB).d(position - this.adapterSizes.keyAt(iB));
    }

    public o<n<?>> r() {
        return this.itemVHFactoryCache;
    }

    public final r<View, R6.c<Item>, Item, Integer, Boolean> s() {
        return this.onClickListener;
    }

    public final r<View, R6.c<Item>, Item, Integer, Boolean> t() {
        return this.onLongClickListener;
    }

    public final r<View, R6.c<Item>, Item, Integer, Boolean> u() {
        return this.onPreClickListener;
    }

    public final r<View, R6.c<Item>, Item, Integer, Boolean> v() {
        return this.onPreLongClickListener;
    }

    public final s<View, MotionEvent, R6.c<Item>, Item, Integer, Boolean> w() {
        return this.onTouchListener;
    }

    public int x(int order) {
        if (this.globalSize == 0) {
            return 0;
        }
        int iMin = Math.min(order, this.adapters.size());
        int iB = 0;
        for (int i10 = 0; i10 < iMin; i10++) {
            iB += this.adapters.get(i10).b();
        }
        return iB;
    }

    public final n<?> y(int type) {
        return r().get(type);
    }

    public final boolean z() {
        return this.logger.getIsEnabled();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onBindViewHolder(RecyclerView.F holder, int position, List<? extends Object> payloads) {
        C4448t.f(holder, "holder");
        C4448t.f(payloads, "payloads");
        if (!this.legacyBindViewMode) {
            if (z()) {
                Log.v("FastAdapter", "onBindViewHolder: " + position + "/" + holder.getItemViewType() + " isLegacy: false");
            }
            holder.itemView.setTag(R$id.fastadapter_item_adapter, this);
            this.onBindViewHolderListener.a(holder, position, payloads);
        }
        super.onBindViewHolder(holder, position, payloads);
    }
}
