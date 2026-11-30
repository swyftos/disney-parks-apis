package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class b0 extends c5.c implements View.OnClickListener {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final SearchView f1705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SearchableInfo f1706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f1707n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f1708o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f1709p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1710q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1711r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f1712s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1713t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1714u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1715v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1716w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f1717x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1718y;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f1719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f1720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f1721c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f1722d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f1723e;

        public a(View view) {
            this.f1719a = (TextView) view.findViewById(R.id.text1);
            this.f1720b = (TextView) view.findViewById(R.id.text2);
            this.f1721c = (ImageView) view.findViewById(R.id.icon1);
            this.f1722d = (ImageView) view.findViewById(R.id.icon2);
            this.f1723e = (ImageView) view.findViewById(i.f.f12235q);
        }
    }

    public b0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f1710q = false;
        this.f1711r = 1;
        this.f1713t = -1;
        this.f1714u = -1;
        this.f1715v = -1;
        this.f1716w = -1;
        this.f1717x = -1;
        this.f1718y = -1;
        this.f1705l = searchView;
        this.f1706m = searchableInfo;
        this.f1709p = searchView.getSuggestionCommitIconResId();
        this.f1707n = context;
        this.f1708o = weakHashMap;
    }

    private void A(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable j(String str) {
        Drawable.ConstantState constantState = this.f1708o.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence k(CharSequence charSequence) {
        if (this.f1712s == null) {
            TypedValue typedValue = new TypedValue();
            this.f1707n.getTheme().resolveAttribute(i.a.P, typedValue, true);
            this.f1712s = this.f1707n.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1712s, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable l(ComponentName componentName) {
        PackageManager packageManager = this.f1707n.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            componentName.flattenToShortString();
            return null;
        } catch (PackageManager.NameNotFoundException e6) {
            e6.toString();
            return null;
        }
    }

    private Drawable m(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f1708o.containsKey(strFlattenToShortString)) {
            Drawable drawableL = l(componentName);
            this.f1708o.put(strFlattenToShortString, drawableL != null ? drawableL.getConstantState() : null);
            return drawableL;
        }
        Drawable.ConstantState constantState = this.f1708o.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f1707n.getResources());
    }

    public static String n(Cursor cursor, String str) {
        return v(cursor, cursor.getColumnIndex(str));
    }

    private Drawable o() {
        Drawable drawableM = m(this.f1706m.getSearchActivity());
        return drawableM != null ? drawableM : this.f1707n.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable p(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return q(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f1707n.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                    return drawableCreateFromStream;
                } catch (IOException unused2) {
                    uri.toString();
                    return drawableCreateFromStream;
                }
            } catch (Throwable th) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused3) {
                    uri.toString();
                }
                throw th;
            }
        } catch (FileNotFoundException e6) {
            Objects.toString(uri);
            e6.getMessage();
            return null;
        }
        Objects.toString(uri);
        e6.getMessage();
        return null;
    }

    private Drawable r(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i6 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1707n.getPackageName() + "/" + i6;
            Drawable drawableJ = j(str2);
            if (drawableJ != null) {
                return drawableJ;
            }
            Drawable drawable = androidx.core.content.a.getDrawable(this.f1707n, i6);
            z(str2, drawable);
            return drawable;
        } catch (Resources.NotFoundException unused) {
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableJ2 = j(str);
            if (drawableJ2 != null) {
                return drawableJ2;
            }
            Drawable drawableP = p(Uri.parse(str));
            z(str, drawableP);
            return drawableP;
        }
    }

    private Drawable s(Cursor cursor) {
        int i6 = this.f1716w;
        if (i6 == -1) {
            return null;
        }
        Drawable drawableR = r(cursor.getString(i6));
        return drawableR != null ? drawableR : o();
    }

    private Drawable t(Cursor cursor) {
        int i6 = this.f1717x;
        if (i6 == -1) {
            return null;
        }
        return r(cursor.getString(i6));
    }

    private static String v(Cursor cursor, int i6) {
        if (i6 == -1) {
            return null;
        }
        try {
            return cursor.getString(i6);
        } catch (Exception unused) {
            return null;
        }
    }

    private void x(ImageView imageView, Drawable drawable, int i6) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i6);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void y(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    private void z(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1708o.put(str, drawable.getConstantState());
        }
    }

    @Override // c5.a, c5.b.a
    public void a(Cursor cursor) {
        if (this.f1710q) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f1713t = cursor.getColumnIndex("suggest_text_1");
                this.f1714u = cursor.getColumnIndex("suggest_text_2");
                this.f1715v = cursor.getColumnIndex("suggest_text_2_url");
                this.f1716w = cursor.getColumnIndex("suggest_icon_1");
                this.f1717x = cursor.getColumnIndex("suggest_icon_2");
                this.f1718y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // c5.b.a
    public Cursor c(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f1705l.getVisibility() == 0 && this.f1705l.getWindowVisibility() == 0) {
            try {
                Cursor cursorU = u(this.f1706m, string, 50);
                if (cursorU != null) {
                    cursorU.getCount();
                    return cursorU;
                }
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // c5.a, c5.b.a
    public CharSequence convertToString(Cursor cursor) {
        String strN;
        String strN2;
        if (cursor == null) {
            return null;
        }
        String strN3 = n(cursor, "suggest_intent_query");
        if (strN3 != null) {
            return strN3;
        }
        if (this.f1706m.shouldRewriteQueryFromData() && (strN2 = n(cursor, "suggest_intent_data")) != null) {
            return strN2;
        }
        if (!this.f1706m.shouldRewriteQueryFromText() || (strN = n(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strN;
    }

    @Override // c5.a
    public void d(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i6 = this.f1718y;
        int i7 = i6 != -1 ? cursor.getInt(i6) : 0;
        if (aVar.f1719a != null) {
            y(aVar.f1719a, v(cursor, this.f1713t));
        }
        if (aVar.f1720b != null) {
            String strV = v(cursor, this.f1715v);
            CharSequence charSequenceK = strV != null ? k(strV) : v(cursor, this.f1714u);
            if (TextUtils.isEmpty(charSequenceK)) {
                TextView textView = aVar.f1719a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f1719a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f1719a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f1719a.setMaxLines(1);
                }
            }
            y(aVar.f1720b, charSequenceK);
        }
        ImageView imageView = aVar.f1721c;
        if (imageView != null) {
            x(imageView, s(cursor), 4);
        }
        ImageView imageView2 = aVar.f1722d;
        if (imageView2 != null) {
            x(imageView2, t(cursor), 8);
        }
        int i8 = this.f1711r;
        if (i8 != 2 && (i8 != 1 || (i7 & 1) == 0)) {
            aVar.f1723e.setVisibility(8);
            return;
        }
        aVar.f1723e.setVisibility(0);
        aVar.f1723e.setTag(aVar.f1719a.getText());
        aVar.f1723e.setOnClickListener(this);
    }

    @Override // c5.c, c5.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewG = super.g(context, cursor, viewGroup);
        viewG.setTag(new a(viewG));
        ((ImageView) viewG.findViewById(i.f.f12235q)).setImageResource(this.f1709p);
        return viewG;
    }

    @Override // c5.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i6, view, viewGroup);
        } catch (RuntimeException e6) {
            View viewF = f(this.f1707n, b(), viewGroup);
            if (viewF != null) {
                ((a) viewF.getTag()).f1719a.setText(e6.toString());
            }
            return viewF;
        }
    }

    @Override // c5.a, android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i6, view, viewGroup);
        } catch (RuntimeException e6) {
            View viewG = g(this.f1707n, b(), viewGroup);
            if (viewG != null) {
                ((a) viewG.getTag()).f1719a.setText(e6.toString());
            }
            return viewG;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        A(b());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        A(b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1705l.x((CharSequence) tag);
        }
    }

    Drawable q(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f1707n.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    Cursor u(SearchableInfo searchableInfo, String str, int i6) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i6 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i6));
        }
        return this.f1707n.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public void w(int i6) {
        this.f1711r = i6;
    }
}
