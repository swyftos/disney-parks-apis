package androidx.appcompat.app;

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
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class AlertController {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    NestedScrollView f15234A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Drawable f15236C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ImageView f15237D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private TextView f15238E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private TextView f15239F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private View f15240G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    ListAdapter f15241H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f15243J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f15244K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    int f15245L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    int f15246M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    int f15247N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    int f15248O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f15249P;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    Handler f15251R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o f15254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Window f15255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f15257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f15258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ListView f15259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f15260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15263k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15264l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f15265m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Button f15267o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f15268p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Message f15269q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f15270r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Button f15271s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f15272t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Message f15273u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f15274v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Button f15275w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f15276x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Message f15277y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f15278z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f15266n = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f15235B = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    int f15242I = -1;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f15250Q = 0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final View.OnClickListener f15252S = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f15279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f15280b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecycleListView);
            this.f15280b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.RecycleListView_paddingBottomNoButtons, -1);
            this.f15279a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.RecycleListView_paddingTopNoTitle, -1);
        }

        public void a(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f15279a, getPaddingRight(), z11 ? getPaddingBottom() : this.f15280b);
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
            if (view == alertController.f15267o && (message3 = alertController.f15269q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f15271s || (message2 = alertController.f15273u) == null) {
                messageObtain = (view != alertController.f15275w || (message = alertController.f15277y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f15251R.obtainMessage(1, alertController2.f15254b).sendToTarget();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f15282A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f15283B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f15284C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f15285D;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public boolean[] f15287F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public boolean f15288G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public boolean f15289H;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f15291J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public Cursor f15292K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public String f15293L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public String f15294M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public AdapterView.OnItemSelectedListener f15295N;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f15298b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f15300d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f15302f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f15303g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f15304h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f15305i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f15306j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f15307k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f15308l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Drawable f15309m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f15310n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CharSequence f15311o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Drawable f15312p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f15313q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f15315s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f15316t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f15317u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CharSequence[] f15318v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ListAdapter f15319w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f15320x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f15321y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View f15322z;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15299c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15301e = 0;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public boolean f15286E = false;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f15290I = -1;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public boolean f15296O = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f15314r = true;

        class a extends ArrayAdapter<CharSequence> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f15323a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f15323a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = b.this.f15287F;
                if (zArr != null && zArr[i10]) {
                    this.f15323a.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        class C0185b extends CursorAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f15325a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f15326b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ RecycleListView f15327c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AlertController f15328d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0185b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f15327c = recycleListView;
                this.f15328d = alertController;
                Cursor cursor2 = getCursor();
                this.f15325a = cursor2.getColumnIndexOrThrow(b.this.f15293L);
                this.f15326b = cursor2.getColumnIndexOrThrow(b.this.f15294M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f15325a));
                this.f15327c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f15326b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f15298b.inflate(this.f15328d.f15246M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AlertController f15330a;

            c(AlertController alertController) {
                this.f15330a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                b.this.f15320x.onClick(this.f15330a.f15254b, i10);
                if (b.this.f15289H) {
                    return;
                }
                this.f15330a.f15254b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f15332a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AlertController f15333b;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f15332a = recycleListView;
                this.f15333b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                boolean[] zArr = b.this.f15287F;
                if (zArr != null) {
                    zArr[i10] = this.f15332a.isItemChecked(i10);
                }
                b.this.f15291J.onClick(this.f15333b.f15254b, i10, this.f15332a.isItemChecked(i10));
            }
        }

        public b(Context context) {
            this.f15297a = context;
            this.f15298b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            b bVar;
            AlertController alertController2;
            ListAdapter dVar;
            RecycleListView recycleListView = (RecycleListView) this.f15298b.inflate(alertController.f15245L, (ViewGroup) null);
            if (!this.f15288G) {
                bVar = this;
                alertController2 = alertController;
                int i10 = bVar.f15289H ? alertController2.f15247N : alertController2.f15248O;
                if (bVar.f15292K != null) {
                    dVar = new SimpleCursorAdapter(bVar.f15297a, i10, bVar.f15292K, new String[]{bVar.f15293L}, new int[]{R.id.text1});
                } else {
                    dVar = bVar.f15319w;
                    if (dVar == null) {
                        dVar = new d(bVar.f15297a, i10, R.id.text1, bVar.f15318v);
                    }
                }
            } else if (this.f15292K == null) {
                bVar = this;
                dVar = bVar.new a(this.f15297a, alertController.f15246M, R.id.text1, this.f15318v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                bVar = this;
                alertController2 = alertController;
                dVar = bVar.new C0185b(bVar.f15297a, bVar.f15292K, false, recycleListView, alertController2);
            }
            alertController2.f15241H = dVar;
            alertController2.f15242I = bVar.f15290I;
            if (bVar.f15320x != null) {
                recycleListView.setOnItemClickListener(bVar.new c(alertController2));
            } else if (bVar.f15291J != null) {
                recycleListView.setOnItemClickListener(bVar.new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = bVar.f15295N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (bVar.f15289H) {
                recycleListView.setChoiceMode(1);
            } else if (bVar.f15288G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f15259g = recycleListView;
        }

        public void a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f15303g;
            if (view != null) {
                alertController.k(view);
            } else {
                CharSequence charSequence = this.f15302f;
                if (charSequence != null) {
                    alertController.p(charSequence);
                }
                Drawable drawable = this.f15300d;
                if (drawable != null) {
                    alertController.m(drawable);
                }
                int i10 = this.f15299c;
                if (i10 != 0) {
                    alertController.l(i10);
                }
                int i11 = this.f15301e;
                if (i11 != 0) {
                    alertController.l(alertController.c(i11));
                }
            }
            CharSequence charSequence2 = this.f15304h;
            if (charSequence2 != null) {
                alertController.n(charSequence2);
            }
            CharSequence charSequence3 = this.f15305i;
            if (charSequence3 == null && this.f15306j == null) {
                alertController2 = alertController;
            } else {
                alertController.j(-1, charSequence3, this.f15307k, null, this.f15306j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f15308l;
            if (charSequence4 != null || this.f15309m != null) {
                alertController2.j(-2, charSequence4, this.f15310n, null, this.f15309m);
            }
            CharSequence charSequence5 = this.f15311o;
            if (charSequence5 != null || this.f15312p != null) {
                alertController2.j(-3, charSequence5, this.f15313q, null, this.f15312p);
            }
            if (this.f15318v != null || this.f15292K != null || this.f15319w != null) {
                b(alertController2);
            }
            View view2 = this.f15322z;
            if (view2 != null) {
                if (this.f15286E) {
                    alertController2.s(view2, this.f15282A, this.f15283B, this.f15284C, this.f15285D);
                    return;
                } else {
                    alertController2.r(view2);
                    return;
                }
            }
            int i12 = this.f15321y;
            if (i12 != 0) {
                alertController2.q(i12);
            }
        }
    }

    private static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<DialogInterface> f15335a;

        public c(DialogInterface dialogInterface) {
            this.f15335a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f15335a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, o oVar, Window window) {
        this.f15253a = context;
        this.f15254b = oVar;
        this.f15255c = window;
        this.f15251R = new c(oVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.AlertDialog, R$attr.alertDialogStyle, 0);
        this.f15243J = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_android_layout, 0);
        this.f15244K = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.f15245L = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listLayout, 0);
        this.f15246M = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.f15247N = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.f15248O = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listItemLayout, 0);
        this.f15249P = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AlertDialog_showTitle, true);
        this.f15256d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.AlertDialog_buttonIconDimen, 0);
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
        int i10 = this.f15244K;
        if (i10 == 0) {
            return this.f15243J;
        }
        return this.f15250Q == 1 ? i10 : this.f15243J;
    }

    private void o(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.f15255c.findViewById(R$id.scrollIndicatorUp);
        View viewFindViewById2 = this.f15255c.findViewById(R$id.scrollIndicatorDown);
        Q.B0(view, i10, i11);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void t(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f15267o = button;
        button.setOnClickListener(this.f15252S);
        if (TextUtils.isEmpty(this.f15268p) && this.f15270r == null) {
            this.f15267o.setVisibility(8);
            i10 = 0;
        } else {
            this.f15267o.setText(this.f15268p);
            Drawable drawable = this.f15270r;
            if (drawable != null) {
                int i11 = this.f15256d;
                drawable.setBounds(0, 0, i11, i11);
                this.f15267o.setCompoundDrawables(this.f15270r, null, null, null);
            }
            this.f15267o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f15271s = button2;
        button2.setOnClickListener(this.f15252S);
        if (TextUtils.isEmpty(this.f15272t) && this.f15274v == null) {
            this.f15271s.setVisibility(8);
        } else {
            this.f15271s.setText(this.f15272t);
            Drawable drawable2 = this.f15274v;
            if (drawable2 != null) {
                int i12 = this.f15256d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f15271s.setCompoundDrawables(this.f15274v, null, null, null);
            }
            this.f15271s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f15275w = button3;
        button3.setOnClickListener(this.f15252S);
        if (TextUtils.isEmpty(this.f15276x) && this.f15278z == null) {
            this.f15275w.setVisibility(8);
        } else {
            this.f15275w.setText(this.f15276x);
            Drawable drawable3 = this.f15278z;
            if (drawable3 != null) {
                int i13 = this.f15256d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f15275w.setCompoundDrawables(this.f15278z, null, null, null);
            }
            this.f15275w.setVisibility(0);
            i10 |= 4;
        }
        if (y(this.f15253a)) {
            if (i10 == 1) {
                b(this.f15267o);
            } else if (i10 == 2) {
                b(this.f15271s);
            } else if (i10 == 4) {
                b(this.f15275w);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f15255c.findViewById(R$id.scrollView);
        this.f15234A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f15234A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f15239F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f15258f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f15234A.removeView(this.f15239F);
        if (this.f15259g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f15234A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f15234A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f15259g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void v(ViewGroup viewGroup) {
        View viewInflate = this.f15260h;
        if (viewInflate == null) {
            viewInflate = this.f15261i != 0 ? LayoutInflater.from(this.f15253a).inflate(this.f15261i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !a(viewInflate)) {
            this.f15255c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f15255c.findViewById(R$id.custom);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f15266n) {
            frameLayout.setPadding(this.f15262j, this.f15263k, this.f15264l, this.f15265m);
        }
        if (this.f15259g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void w(ViewGroup viewGroup) {
        if (this.f15240G != null) {
            viewGroup.addView(this.f15240G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f15255c.findViewById(R$id.title_template).setVisibility(8);
            return;
        }
        this.f15237D = (ImageView) this.f15255c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f15257e) || !this.f15249P) {
            this.f15255c.findViewById(R$id.title_template).setVisibility(8);
            this.f15237D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f15255c.findViewById(R$id.alertTitle);
        this.f15238E = textView;
        textView.setText(this.f15257e);
        int i10 = this.f15235B;
        if (i10 != 0) {
            this.f15237D.setImageResource(i10);
            return;
        }
        Drawable drawable = this.f15236C;
        if (drawable != null) {
            this.f15237D.setImageDrawable(drawable);
        } else {
            this.f15238E.setPadding(this.f15237D.getPaddingLeft(), this.f15237D.getPaddingTop(), this.f15237D.getPaddingRight(), this.f15237D.getPaddingBottom());
            this.f15237D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f15255c.findViewById(R$id.parentPanel);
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
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupH == null || viewGroupH.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (viewGroupH3 == null || viewGroupH3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupH2 != null && (viewFindViewById2 = viewGroupH2.findViewById(R$id.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.f15234A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f15258f == null && this.f15259g == null) ? null : viewGroupH.findViewById(R$id.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupH2 != null && (viewFindViewById = viewGroupH2.findViewById(R$id.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f15259g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z11, z12);
        }
        if (!z10) {
            View view = this.f15259g;
            if (view == null) {
                view = this.f15234A;
            }
            if (view != null) {
                o(viewGroupH2, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f15259g;
        if (listView2 == null || (listAdapter = this.f15241H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = this.f15242I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }

    private static boolean y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f15253a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f15259g;
    }

    public void e() {
        this.f15254b.setContentView(i());
        x();
    }

    public boolean f(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f15234A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public boolean g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f15234A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public void j(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f15251R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f15276x = charSequence;
            this.f15277y = message;
            this.f15278z = drawable;
        } else if (i10 == -2) {
            this.f15272t = charSequence;
            this.f15273u = message;
            this.f15274v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f15268p = charSequence;
            this.f15269q = message;
            this.f15270r = drawable;
        }
    }

    public void k(View view) {
        this.f15240G = view;
    }

    public void l(int i10) {
        this.f15236C = null;
        this.f15235B = i10;
        ImageView imageView = this.f15237D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f15237D.setImageResource(this.f15235B);
            }
        }
    }

    public void m(Drawable drawable) {
        this.f15236C = drawable;
        this.f15235B = 0;
        ImageView imageView = this.f15237D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f15237D.setImageDrawable(drawable);
            }
        }
    }

    public void n(CharSequence charSequence) {
        this.f15258f = charSequence;
        TextView textView = this.f15239F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void p(CharSequence charSequence) {
        this.f15257e = charSequence;
        TextView textView = this.f15238E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(int i10) {
        this.f15260h = null;
        this.f15261i = i10;
        this.f15266n = false;
    }

    public void r(View view) {
        this.f15260h = view;
        this.f15261i = 0;
        this.f15266n = false;
    }

    public void s(View view, int i10, int i11, int i12, int i13) {
        this.f15260h = view;
        this.f15261i = 0;
        this.f15266n = true;
        this.f15262j = i10;
        this.f15263k = i11;
        this.f15264l = i12;
        this.f15265m = i13;
    }
}
