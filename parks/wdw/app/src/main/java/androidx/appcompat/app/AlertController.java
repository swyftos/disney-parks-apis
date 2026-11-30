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
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.r0;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class AlertController {
    NestedScrollView A;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    Handler R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final m f828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Window f829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ListView f833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f838l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f839m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Button f841o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f842p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Message f843q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f844r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Button f845s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f846t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Message f847u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f848v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Button f849w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f850x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Message f851y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f852z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f840n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f854b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.j.RecycleListView);
            this.f854b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i.j.RecycleListView_paddingBottomNoButtons, -1);
            this.f853a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i.j.RecycleListView_paddingTopNoTitle, -1);
        }

        public void b(boolean z5, boolean z6) {
            if (z6 && z5) {
                return;
            }
            setPadding(getPaddingLeft(), z5 ? getPaddingTop() : this.f853a, getPaddingRight(), z6 ? getPaddingBottom() : this.f854b);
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
            if (view == alertController.f841o && (message3 = alertController.f843q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f845s || (message2 = alertController.f847u) == null) {
                messageObtain = (view != alertController.f849w || (message = alertController.f851y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f828b).sendToTarget();
        }
    }

    public static class b {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public AdapterView.OnItemSelectedListener N;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f857b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f859d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f861f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f862g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f863h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f864i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f865j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f866k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f867l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Drawable f868m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f869n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CharSequence f870o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Drawable f871p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f872q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f874s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f875t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f876u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CharSequence[] f877v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ListAdapter f878w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f879x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f880y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View f881z;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f858c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f860e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean O = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f873r = true;

        class a extends ArrayAdapter<CharSequence> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f882a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i6, int i7, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i6, i7, charSequenceArr);
                this.f882a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i6, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i6, view, viewGroup);
                boolean[] zArr = b.this.F;
                if (zArr != null && zArr[i6]) {
                    this.f882a.setItemChecked(i6, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        class C0012b extends CursorAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f884a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f885b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ RecycleListView f886c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AlertController f887d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0012b(Context context, Cursor cursor, boolean z5, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z5);
                this.f886c = recycleListView;
                this.f887d = alertController;
                Cursor cursor2 = getCursor();
                this.f884a = cursor2.getColumnIndexOrThrow(b.this.L);
                this.f885b = cursor2.getColumnIndexOrThrow(b.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f884a));
                this.f886c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f885b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f857b.inflate(this.f887d.M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AlertController f889a;

            c(AlertController alertController) {
                this.f889a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
                b.this.f879x.onClick(this.f889a.f828b, i6);
                if (b.this.H) {
                    return;
                }
                this.f889a.f828b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f891a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AlertController f892b;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f891a = recycleListView;
                this.f892b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
                boolean[] zArr = b.this.F;
                if (zArr != null) {
                    zArr[i6] = this.f891a.isItemChecked(i6);
                }
                b.this.J.onClick(this.f892b.f828b, i6, this.f891a.isItemChecked(i6));
            }
        }

        public b(Context context) {
            this.f856a = context;
            this.f857b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            b bVar;
            AlertController alertController2;
            ListAdapter dVar;
            RecycleListView recycleListView = (RecycleListView) this.f857b.inflate(alertController.L, (ViewGroup) null);
            if (!this.G) {
                bVar = this;
                alertController2 = alertController;
                int i6 = bVar.H ? alertController2.N : alertController2.O;
                if (bVar.K != null) {
                    dVar = new SimpleCursorAdapter(bVar.f856a, i6, bVar.K, new String[]{bVar.L}, new int[]{R.id.text1});
                } else {
                    dVar = bVar.f878w;
                    if (dVar == null) {
                        dVar = new d(bVar.f856a, i6, R.id.text1, bVar.f877v);
                    }
                }
            } else if (this.K == null) {
                bVar = this;
                dVar = bVar.new a(this.f856a, alertController.M, R.id.text1, this.f877v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                bVar = this;
                alertController2 = alertController;
                dVar = bVar.new C0012b(bVar.f856a, bVar.K, false, recycleListView, alertController2);
            }
            alertController2.H = dVar;
            alertController2.I = bVar.I;
            if (bVar.f879x != null) {
                recycleListView.setOnItemClickListener(bVar.new c(alertController2));
            } else if (bVar.J != null) {
                recycleListView.setOnItemClickListener(bVar.new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = bVar.N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (bVar.H) {
                recycleListView.setChoiceMode(1);
            } else if (bVar.G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f833g = recycleListView;
        }

        public void a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f862g;
            if (view != null) {
                alertController.m(view);
            } else {
                CharSequence charSequence = this.f861f;
                if (charSequence != null) {
                    alertController.r(charSequence);
                }
                Drawable drawable = this.f859d;
                if (drawable != null) {
                    alertController.o(drawable);
                }
                int i6 = this.f858c;
                if (i6 != 0) {
                    alertController.n(i6);
                }
                int i7 = this.f860e;
                if (i7 != 0) {
                    alertController.n(alertController.d(i7));
                }
            }
            CharSequence charSequence2 = this.f863h;
            if (charSequence2 != null) {
                alertController.p(charSequence2);
            }
            CharSequence charSequence3 = this.f864i;
            if (charSequence3 == null && this.f865j == null) {
                alertController2 = alertController;
            } else {
                alertController.k(-1, charSequence3, this.f866k, null, this.f865j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f867l;
            if (charSequence4 != null || this.f868m != null) {
                alertController2.k(-2, charSequence4, this.f869n, null, this.f868m);
            }
            CharSequence charSequence5 = this.f870o;
            if (charSequence5 != null || this.f871p != null) {
                alertController2.k(-3, charSequence5, this.f872q, null, this.f871p);
            }
            if (this.f877v != null || this.K != null || this.f878w != null) {
                b(alertController2);
            }
            View view2 = this.f881z;
            if (view2 != null) {
                if (this.E) {
                    alertController2.u(view2, this.A, this.B, this.C, this.D);
                    return;
                } else {
                    alertController2.t(view2);
                    return;
                }
            }
            int i8 = this.f880y;
            if (i8 != 0) {
                alertController2.s(i8);
            }
        }
    }

    private static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<DialogInterface> f894a;

        public c(DialogInterface dialogInterface) {
            this.f894a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == -3 || i6 == -2 || i6 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f894a.get(), message.what);
            } else {
                if (i6 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i6, int i7, CharSequence[] charSequenceArr) {
            super(context, i6, i7, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, m mVar, Window window) {
        this.f827a = context;
        this.f828b = mVar;
        this.f829c = window;
        this.R = new c(mVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, i.j.AlertDialog, i.a.alertDialogStyle, 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(i.j.AlertDialog_android_layout, 0);
        this.K = typedArrayObtainStyledAttributes.getResourceId(i.j.AlertDialog_buttonPanelSideLayout, 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(i.j.AlertDialog_listLayout, 0);
        this.M = typedArrayObtainStyledAttributes.getResourceId(i.j.AlertDialog_multiChoiceItemLayout, 0);
        this.N = typedArrayObtainStyledAttributes.getResourceId(i.j.AlertDialog_singleChoiceItemLayout, 0);
        this.O = typedArrayObtainStyledAttributes.getResourceId(i.j.AlertDialog_listItemLayout, 0);
        this.P = typedArrayObtainStyledAttributes.getBoolean(i.j.AlertDialog_showTitle, true);
        this.f830d = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.j.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        mVar.supportRequestWindowFeature(1);
    }

    private static boolean A(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i.a.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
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

    private ViewGroup i(View view, View view2) {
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

    private int j() {
        int i6 = this.K;
        return (i6 != 0 && this.Q == 1) ? i6 : this.J;
    }

    private void q(ViewGroup viewGroup, View view, int i6, int i7) {
        View viewFindViewById = this.f829c.findViewById(i.f.scrollIndicatorUp);
        View viewFindViewById2 = this.f829c.findViewById(i.f.scrollIndicatorDown);
        r0.D0(view, i6, i7);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void v(ViewGroup viewGroup) {
        int i6;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f841o = button;
        button.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f842p) && this.f844r == null) {
            this.f841o.setVisibility(8);
            i6 = 0;
        } else {
            this.f841o.setText(this.f842p);
            Drawable drawable = this.f844r;
            if (drawable != null) {
                int i7 = this.f830d;
                drawable.setBounds(0, 0, i7, i7);
                this.f841o.setCompoundDrawables(this.f844r, null, null, null);
            }
            this.f841o.setVisibility(0);
            i6 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f845s = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f846t) && this.f848v == null) {
            this.f845s.setVisibility(8);
        } else {
            this.f845s.setText(this.f846t);
            Drawable drawable2 = this.f848v;
            if (drawable2 != null) {
                int i8 = this.f830d;
                drawable2.setBounds(0, 0, i8, i8);
                this.f845s.setCompoundDrawables(this.f848v, null, null, null);
            }
            this.f845s.setVisibility(0);
            i6 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f849w = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f850x) && this.f852z == null) {
            this.f849w.setVisibility(8);
        } else {
            this.f849w.setText(this.f850x);
            Drawable drawable3 = this.f852z;
            if (drawable3 != null) {
                int i9 = this.f830d;
                drawable3.setBounds(0, 0, i9, i9);
                this.f849w.setCompoundDrawables(this.f852z, null, null, null);
            }
            this.f849w.setVisibility(0);
            i6 |= 4;
        }
        if (A(this.f827a)) {
            if (i6 == 1) {
                b(this.f841o);
            } else if (i6 == 2) {
                b(this.f845s);
            } else if (i6 == 4) {
                b(this.f849w);
            }
        }
        if (i6 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void w(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f829c.findViewById(i.f.scrollView);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f832f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f833g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f833g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void x(ViewGroup viewGroup) {
        View viewInflate = this.f834h;
        if (viewInflate == null) {
            viewInflate = this.f835i != 0 ? LayoutInflater.from(this.f827a).inflate(this.f835i, viewGroup, false) : null;
        }
        boolean z5 = viewInflate != null;
        if (!z5 || !a(viewInflate)) {
            this.f829c.setFlags(131072, 131072);
        }
        if (!z5) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f829c.findViewById(i.f.custom);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f840n) {
            frameLayout.setPadding(this.f836j, this.f837k, this.f838l, this.f839m);
        }
        if (this.f833g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void y(ViewGroup viewGroup) {
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f829c.findViewById(i.f.title_template).setVisibility(8);
            return;
        }
        this.D = (ImageView) this.f829c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f831e) || !this.P) {
            this.f829c.findViewById(i.f.title_template).setVisibility(8);
            this.D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f829c.findViewById(i.f.alertTitle);
        this.E = textView;
        textView.setText(this.f831e);
        int i6 = this.B;
        if (i6 != 0) {
            this.D.setImageResource(i6);
            return;
        }
        Drawable drawable = this.C;
        if (drawable != null) {
            this.D.setImageDrawable(drawable);
        } else {
            this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
            this.D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void z() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f829c.findViewById(i.f.parentPanel);
        View viewFindViewById4 = viewFindViewById3.findViewById(i.f.topPanel);
        View viewFindViewById5 = viewFindViewById3.findViewById(i.f.contentPanel);
        View viewFindViewById6 = viewFindViewById3.findViewById(i.f.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(i.f.customPanel);
        x(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(i.f.topPanel);
        View viewFindViewById8 = viewGroup.findViewById(i.f.contentPanel);
        View viewFindViewById9 = viewGroup.findViewById(i.f.buttonPanel);
        ViewGroup viewGroupI = i(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupI2 = i(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupI3 = i(viewFindViewById9, viewFindViewById6);
        w(viewGroupI2);
        v(viewGroupI3);
        y(viewGroupI);
        boolean z5 = viewGroup.getVisibility() != 8;
        boolean z6 = (viewGroupI == null || viewGroupI.getVisibility() == 8) ? 0 : 1;
        boolean z7 = (viewGroupI3 == null || viewGroupI3.getVisibility() == 8) ? false : true;
        if (!z7 && viewGroupI2 != null && (viewFindViewById2 = viewGroupI2.findViewById(i.f.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z6 != 0) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f832f == null && this.f833g == null) ? null : viewGroupI.findViewById(i.f.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupI2 != null && (viewFindViewById = viewGroupI2.findViewById(i.f.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f833g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).b(z6, z7);
        }
        if (!z5) {
            View view = this.f833g;
            if (view == null) {
                view = this.A;
            }
            if (view != null) {
                q(viewGroupI2, view, z6 | (z7 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f833g;
        if (listView2 == null || (listAdapter = this.H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i6 = this.I;
        if (i6 > -1) {
            listView2.setItemChecked(i6, true);
            listView2.setSelection(i6);
        }
    }

    public Button c(int i6) {
        if (i6 == -3) {
            return this.f849w;
        }
        if (i6 == -2) {
            return this.f845s;
        }
        if (i6 != -1) {
            return null;
        }
        return this.f841o;
    }

    public int d(int i6) {
        TypedValue typedValue = new TypedValue();
        this.f827a.getTheme().resolveAttribute(i6, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView e() {
        return this.f833g;
    }

    public void f() {
        this.f828b.setContentView(j());
        z();
    }

    public boolean g(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    public boolean h(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    public void k(int i6, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i6, onClickListener);
        }
        if (i6 == -3) {
            this.f850x = charSequence;
            this.f851y = message;
            this.f852z = drawable;
        } else if (i6 == -2) {
            this.f846t = charSequence;
            this.f847u = message;
            this.f848v = drawable;
        } else {
            if (i6 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f842p = charSequence;
            this.f843q = message;
            this.f844r = drawable;
        }
    }

    public void l(int i6) {
        this.Q = i6;
    }

    public void m(View view) {
        this.G = view;
    }

    public void n(int i6) {
        this.C = null;
        this.B = i6;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (i6 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageResource(this.B);
            }
        }
    }

    public void o(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageDrawable(drawable);
            }
        }
    }

    public void p(CharSequence charSequence) {
        this.f832f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void r(CharSequence charSequence) {
        this.f831e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void s(int i6) {
        this.f834h = null;
        this.f835i = i6;
        this.f840n = false;
    }

    public void t(View view) {
        this.f834h = view;
        this.f835i = 0;
        this.f840n = false;
    }

    public void u(View view, int i6, int i7, int i8, int i9) {
        this.f834h = view;
        this.f835i = 0;
        this.f840n = true;
        this.f836j = i6;
        this.f837k = i7;
        this.f838l = i8;
        this.f839m = i9;
    }
}
