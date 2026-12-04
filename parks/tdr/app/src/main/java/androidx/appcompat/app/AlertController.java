package androidx.appcompat.app;

import Ta.Q;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class AlertController {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    NestedScrollView f5882A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Drawable f5884C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ImageView f5885D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private TextView f5886E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private TextView f5887F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private View f5888G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    ListAdapter f5889H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f5891J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f5892K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    int f5893L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    int f5894M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    int f5895N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    int f5896O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f5897P;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    Handler f5899R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o f5902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Window f5903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f5905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f5906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ListView f5907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f5908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5913m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Button f5915o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f5916p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Message f5917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f5918r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Button f5919s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f5920t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Message f5921u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f5922v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Button f5923w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f5924x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Message f5925y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f5926z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5914n = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f5883B = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    int f5890I = -1;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f5898Q = 0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final View.OnClickListener f5900S = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5928b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecycleListView);
            this.f5928b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.RecycleListView_paddingBottomNoButtons, -1);
            this.f5927a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.RecycleListView_paddingTopNoTitle, -1);
        }

        public void a(boolean z4, boolean z5) {
            if (z5 && z4) {
                return;
            }
            setPadding(getPaddingLeft(), z4 ? getPaddingTop() : this.f5927a, getPaddingRight(), z5 ? getPaddingBottom() : this.f5928b);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f5915o && (message3 = alertController.f5917q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f5919s || (message2 = alertController.f5921u) == null) {
                messageObtain = (view != alertController.f5923w || (message = alertController.f5925y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f5899R.obtainMessage(1, alertController2.f5902b).sendToTarget();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f5930A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f5931B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f5932C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f5933D;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public boolean[] f5935F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public boolean f5936G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public boolean f5937H;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f5939J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public Cursor f5940K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public String f5941L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public String f5942M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public AdapterView.OnItemSelectedListener f5943N;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f5945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f5946b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f5948d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f5950f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f5951g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f5952h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f5953i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f5954j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f5955k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f5956l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Drawable f5957m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f5958n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CharSequence f5959o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Drawable f5960p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f5961q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f5963s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f5964t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f5965u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CharSequence[] f5966v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ListAdapter f5967w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f5968x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f5969y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View f5970z;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5947c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5949e = 0;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public boolean f5934E = false;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f5938I = -1;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public boolean f5944O = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f5962r = true;

        class a extends ArrayAdapter<CharSequence> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f5971a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i5, int i6, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i5, i6, charSequenceArr);
                this.f5971a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i5, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i5, view, viewGroup);
                boolean[] zArr = b.this.f5935F;
                if (zArr != null && zArr[i5]) {
                    this.f5971a.setItemChecked(i5, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        class C0069b extends CursorAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f5973a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f5974b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ RecycleListView f5975c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AlertController f5976d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0069b(Context context, Cursor cursor, boolean z4, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z4);
                this.f5975c = recycleListView;
                this.f5976d = alertController;
                Cursor cursor2 = getCursor();
                this.f5973a = cursor2.getColumnIndexOrThrow(b.this.f5941L);
                this.f5974b = cursor2.getColumnIndexOrThrow(b.this.f5942M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f5973a));
                this.f5975c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f5974b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f5946b.inflate(this.f5976d.f5894M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AlertController f5978a;

            c(AlertController alertController) {
                this.f5978a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
                b.this.f5968x.onClick(this.f5978a.f5902b, i5);
                if (b.this.f5937H) {
                    return;
                }
                this.f5978a.f5902b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f5980a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AlertController f5981b;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f5980a = recycleListView;
                this.f5981b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
                boolean[] zArr = b.this.f5935F;
                if (zArr != null) {
                    zArr[i5] = this.f5980a.isItemChecked(i5);
                }
                b.this.f5939J.onClick(this.f5981b.f5902b, i5, this.f5980a.isItemChecked(i5));
            }
        }

        public b(Context context) {
            this.f5945a = context;
            this.f5946b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            b bVar;
            AlertController alertController2;
            ListAdapter dVar;
            RecycleListView recycleListView = (RecycleListView) this.f5946b.inflate(alertController.f5893L, (ViewGroup) null);
            if (!this.f5936G) {
                bVar = this;
                alertController2 = alertController;
                int i5 = bVar.f5937H ? alertController2.f5895N : alertController2.f5896O;
                if (bVar.f5940K != null) {
                    dVar = new SimpleCursorAdapter(bVar.f5945a, i5, bVar.f5940K, new String[]{bVar.f5941L}, new int[]{R.id.text1});
                } else {
                    dVar = bVar.f5967w;
                    if (dVar == null) {
                        dVar = new d(bVar.f5945a, i5, R.id.text1, bVar.f5966v);
                    }
                }
            } else if (this.f5940K == null) {
                bVar = this;
                dVar = bVar.new a(this.f5945a, alertController.f5894M, R.id.text1, this.f5966v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                bVar = this;
                alertController2 = alertController;
                dVar = bVar.new C0069b(bVar.f5945a, bVar.f5940K, false, recycleListView, alertController2);
            }
            alertController2.f5889H = dVar;
            alertController2.f5890I = bVar.f5938I;
            if (bVar.f5968x != null) {
                recycleListView.setOnItemClickListener(bVar.new c(alertController2));
            } else if (bVar.f5939J != null) {
                recycleListView.setOnItemClickListener(bVar.new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = bVar.f5943N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (bVar.f5937H) {
                recycleListView.setChoiceMode(1);
            } else if (bVar.f5936G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f5907g = recycleListView;
        }

        public void a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f5951g;
            if (view != null) {
                alertController.k(view);
            } else {
                CharSequence charSequence = this.f5950f;
                if (charSequence != null) {
                    alertController.p(charSequence);
                }
                Drawable drawable = this.f5948d;
                if (drawable != null) {
                    alertController.m(drawable);
                }
                int i5 = this.f5947c;
                if (i5 != 0) {
                    alertController.l(i5);
                }
                int i6 = this.f5949e;
                if (i6 != 0) {
                    alertController.l(alertController.c(i6));
                }
            }
            CharSequence charSequence2 = this.f5952h;
            if (charSequence2 != null) {
                alertController.n(charSequence2);
            }
            CharSequence charSequence3 = this.f5953i;
            if (charSequence3 == null && this.f5954j == null) {
                alertController2 = alertController;
            } else {
                alertController.j(-1, charSequence3, this.f5955k, null, this.f5954j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f5956l;
            if (charSequence4 != null || this.f5957m != null) {
                alertController2.j(-2, charSequence4, this.f5958n, null, this.f5957m);
            }
            CharSequence charSequence5 = this.f5959o;
            if (charSequence5 != null || this.f5960p != null) {
                alertController2.j(-3, charSequence5, this.f5961q, null, this.f5960p);
            }
            if (this.f5966v != null || this.f5940K != null || this.f5967w != null) {
                b(alertController2);
            }
            View view2 = this.f5970z;
            if (view2 != null) {
                if (this.f5934E) {
                    alertController2.s(view2, this.f5930A, this.f5931B, this.f5932C, this.f5933D);
                    return;
                } else {
                    alertController2.r(view2);
                    return;
                }
            }
            int i7 = this.f5969y;
            if (i7 != 0) {
                alertController2.q(i7);
            }
        }
    }

    private static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<DialogInterface> f5983a;

        public c(DialogInterface dialogInterface) {
            this.f5983a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i5 = message.what;
            if (i5 == -3 || i5 == -2 || i5 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f5983a.get(), message.what);
            } else {
                if (i5 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i5, int i6, CharSequence[] charSequenceArr) {
            super(context, i5, i6, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i5) {
            return i5;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, o oVar, Window window) {
        this.f5901a = context;
        this.f5902b = oVar;
        this.f5903c = window;
        this.f5899R = new c(oVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.AlertDialog, R$attr.alertDialogStyle, 0);
        this.f5891J = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_android_layout, 0);
        this.f5892K = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.f5893L = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listLayout, 0);
        this.f5894M = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.f5895N = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.f5896O = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listItemLayout, 0);
        this.f5897P = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AlertDialog_showTitle, true);
        this.f5904d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        oVar.h(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    private ViewGroup h(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int i() {
        int i5 = this.f5892K;
        if (i5 == 0) {
            return this.f5891J;
        }
        return this.f5898Q == 1 ? i5 : this.f5891J;
    }

    private void o(ViewGroup viewGroup, View view, int i5, int i6) {
        View viewFindViewById = this.f5903c.findViewById(R$id.scrollIndicatorUp);
        View viewFindViewById2 = this.f5903c.findViewById(R$id.scrollIndicatorDown);
        Q.B0(view, i5, i6);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void t(ViewGroup viewGroup) {
        int i5;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f5915o = button;
        button.setOnClickListener(this.f5900S);
        if (TextUtils.isEmpty(this.f5916p) && this.f5918r == null) {
            this.f5915o.setVisibility(8);
            i5 = 0;
        } else {
            this.f5915o.setText(this.f5916p);
            Drawable drawable = this.f5918r;
            if (drawable != null) {
                int i6 = this.f5904d;
                drawable.setBounds(0, 0, i6, i6);
                this.f5915o.setCompoundDrawables(this.f5918r, null, null, null);
            }
            this.f5915o.setVisibility(0);
            i5 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f5919s = button2;
        button2.setOnClickListener(this.f5900S);
        if (TextUtils.isEmpty(this.f5920t) && this.f5922v == null) {
            this.f5919s.setVisibility(8);
        } else {
            this.f5919s.setText(this.f5920t);
            Drawable drawable2 = this.f5922v;
            if (drawable2 != null) {
                int i7 = this.f5904d;
                drawable2.setBounds(0, 0, i7, i7);
                this.f5919s.setCompoundDrawables(this.f5922v, null, null, null);
            }
            this.f5919s.setVisibility(0);
            i5 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f5923w = button3;
        button3.setOnClickListener(this.f5900S);
        if (TextUtils.isEmpty(this.f5924x) && this.f5926z == null) {
            this.f5923w.setVisibility(8);
        } else {
            this.f5923w.setText(this.f5924x);
            Drawable drawable3 = this.f5926z;
            if (drawable3 != null) {
                int i8 = this.f5904d;
                drawable3.setBounds(0, 0, i8, i8);
                this.f5923w.setCompoundDrawables(this.f5926z, null, null, null);
            }
            this.f5923w.setVisibility(0);
            i5 |= 4;
        }
        if (y(this.f5901a)) {
            if (i5 == 1) {
                b(this.f5915o);
            } else if (i5 == 2) {
                b(this.f5919s);
            } else if (i5 == 4) {
                b(this.f5923w);
            }
        }
        if (i5 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f5903c.findViewById(R$id.scrollView);
        this.f5882A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f5882A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f5887F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f5906f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f5882A.removeView(this.f5887F);
        if (this.f5907g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f5882A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f5882A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f5907g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void v(ViewGroup viewGroup) {
        View viewInflate = this.f5908h;
        if (viewInflate == null) {
            viewInflate = this.f5909i != 0 ? LayoutInflater.from(this.f5901a).inflate(this.f5909i, viewGroup, false) : null;
        }
        boolean z4 = viewInflate != null;
        if (!z4 || !a(viewInflate)) {
            this.f5903c.setFlags(131072, 131072);
        }
        if (!z4) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f5903c.findViewById(R$id.custom);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f5914n) {
            frameLayout.setPadding(this.f5910j, this.f5911k, this.f5912l, this.f5913m);
        }
        if (this.f5907g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void w(ViewGroup viewGroup) {
        if (this.f5888G != null) {
            viewGroup.addView(this.f5888G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f5903c.findViewById(R$id.title_template).setVisibility(8);
            return;
        }
        this.f5885D = (ImageView) this.f5903c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f5905e) || !this.f5897P) {
            this.f5903c.findViewById(R$id.title_template).setVisibility(8);
            this.f5885D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f5903c.findViewById(R$id.alertTitle);
        this.f5886E = textView;
        textView.setText(this.f5905e);
        int i5 = this.f5883B;
        if (i5 != 0) {
            this.f5885D.setImageResource(i5);
            return;
        }
        Drawable drawable = this.f5884C;
        if (drawable != null) {
            this.f5885D.setImageDrawable(drawable);
        } else {
            this.f5886E.setPadding(this.f5885D.getPaddingLeft(), this.f5885D.getPaddingTop(), this.f5885D.getPaddingRight(), this.f5885D.getPaddingBottom());
            this.f5885D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f5903c.findViewById(R$id.parentPanel);
        View viewFindViewById4 = viewFindViewById3.findViewById(R$id.topPanel);
        View viewFindViewById5 = viewFindViewById3.findViewById(R$id.contentPanel);
        View viewFindViewById6 = viewFindViewById3.findViewById(R$id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(R$id.customPanel);
        v(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(R$id.topPanel);
        View viewFindViewById8 = viewGroup.findViewById(R$id.contentPanel);
        View viewFindViewById9 = viewGroup.findViewById(R$id.buttonPanel);
        ViewGroup viewGroupH = h(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupH2 = h(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupH3 = h(viewFindViewById9, viewFindViewById6);
        u(viewGroupH2);
        t(viewGroupH3);
        w(viewGroupH);
        boolean z4 = viewGroup.getVisibility() != 8;
        boolean z5 = (viewGroupH == null || viewGroupH.getVisibility() == 8) ? 0 : 1;
        boolean z6 = (viewGroupH3 == null || viewGroupH3.getVisibility() == 8) ? false : true;
        if (!z6 && viewGroupH2 != null && (viewFindViewById2 = viewGroupH2.findViewById(R$id.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z5 != 0) {
            NestedScrollView nestedScrollView = this.f5882A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f5906f == null && this.f5907g == null) ? null : viewGroupH.findViewById(R$id.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupH2 != null && (viewFindViewById = viewGroupH2.findViewById(R$id.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f5907g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z5, z6);
        }
        if (!z4) {
            View view = this.f5907g;
            if (view == null) {
                view = this.f5882A;
            }
            if (view != null) {
                o(viewGroupH2, view, z5 | (z6 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f5907g;
        if (listView2 == null || (listAdapter = this.f5889H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i5 = this.f5890I;
        if (i5 > -1) {
            listView2.setItemChecked(i5, true);
            listView2.setSelection(i5);
        }
    }

    private static boolean y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i5) {
        TypedValue typedValue = new TypedValue();
        this.f5901a.getTheme().resolveAttribute(i5, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f5907g;
    }

    public void e() {
        this.f5902b.setContentView(i());
        x();
    }

    public boolean f(int i5, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f5882A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public boolean g(int i5, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f5882A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public void j(int i5, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f5899R.obtainMessage(i5, onClickListener);
        }
        if (i5 == -3) {
            this.f5924x = charSequence;
            this.f5925y = message;
            this.f5926z = drawable;
        } else if (i5 == -2) {
            this.f5920t = charSequence;
            this.f5921u = message;
            this.f5922v = drawable;
        } else {
            if (i5 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f5916p = charSequence;
            this.f5917q = message;
            this.f5918r = drawable;
        }
    }

    public void k(View view) {
        this.f5888G = view;
    }

    public void l(int i5) {
        this.f5884C = null;
        this.f5883B = i5;
        ImageView imageView = this.f5885D;
        if (imageView != null) {
            if (i5 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f5885D.setImageResource(this.f5883B);
            }
        }
    }

    public void m(Drawable drawable) {
        this.f5884C = drawable;
        this.f5883B = 0;
        ImageView imageView = this.f5885D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f5885D.setImageDrawable(drawable);
            }
        }
    }

    public void n(CharSequence charSequence) {
        this.f5906f = charSequence;
        TextView textView = this.f5887F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void p(CharSequence charSequence) {
        this.f5905e = charSequence;
        TextView textView = this.f5886E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(int i5) {
        this.f5908h = null;
        this.f5909i = i5;
        this.f5914n = false;
    }

    public void r(View view) {
        this.f5908h = view;
        this.f5909i = 0;
        this.f5914n = false;
    }

    public void s(View view, int i5, int i6, int i7, int i8) {
        this.f5908h = view;
        this.f5909i = 0;
        this.f5914n = true;
        this.f5910j = i5;
        this.f5911k = i6;
        this.f5912l = i7;
        this.f5913m = i8;
    }
}
