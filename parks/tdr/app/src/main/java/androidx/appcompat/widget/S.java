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
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SuggestionsAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class S extends p085r0.c implements View.OnClickListener {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final SearchView f6772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SearchableInfo f6773m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f6774n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f6775o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f6776p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6777q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6778r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorStateList f6779s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6780t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6781u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6782v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6783w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6784x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6785y;

    /* JADX INFO: compiled from: SuggestionsAdapter.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f6786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f6787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f6788c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f6789d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f6790e;

        public a(View view) {
            this.f6786a = (TextView) view.findViewById(R.id.text1);
            this.f6787b = (TextView) view.findViewById(R.id.text2);
            this.f6788c = (ImageView) view.findViewById(R.id.icon1);
            this.f6789d = (ImageView) view.findViewById(R.id.icon2);
            this.f6790e = (ImageView) view.findViewById(R$id.edit_query);
        }
    }

    public S(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f6777q = false;
        this.f6778r = 1;
        this.f6780t = -1;
        this.f6781u = -1;
        this.f6782v = -1;
        this.f6783w = -1;
        this.f6784x = -1;
        this.f6785y = -1;
        this.f6772l = searchView;
        this.f6773m = searchableInfo;
        this.f6776p = searchView.getSuggestionCommitIconResId();
        this.f6774n = context;
        this.f6775o = weakHashMap;
    }

    private void A(String str, Drawable drawable) {
        if (drawable != null) {
            this.f6775o.put(str, drawable.getConstantState());
        }
    }

    private void B(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable k(String str) {
        Drawable.ConstantState constantState = this.f6775o.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence l(CharSequence charSequence) {
        if (this.f6779s == null) {
            TypedValue typedValue = new TypedValue();
            this.f6774n.getTheme().resolveAttribute(R$attr.textColorSearchUrl, typedValue, true);
            this.f6779s = this.f6774n.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f6779s, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable m(ComponentName componentName) {
        PackageManager packageManager = this.f6774n.getPackageManager();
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
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e5) {
            Log.w("SuggestionsAdapter", e5.toString());
            return null;
        }
    }

    private Drawable n(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f6775o.containsKey(strFlattenToShortString)) {
            Drawable drawableM = m(componentName);
            this.f6775o.put(strFlattenToShortString, drawableM != null ? drawableM.getConstantState() : null);
            return drawableM;
        }
        Drawable.ConstantState constantState = this.f6775o.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f6774n.getResources());
    }

    public static String o(Cursor cursor, String str) {
        return w(cursor, cursor.getColumnIndex(str));
    }

    private Drawable p() {
        Drawable drawableN = n(this.f6773m.getSearchActivity());
        return drawableN != null ? drawableN : this.f6774n.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable q(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return r(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f6774n.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                    return drawableCreateFromStream;
                } catch (IOException e5) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e5);
                    return drawableCreateFromStream;
                }
            } catch (Throwable th) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e6) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e6);
                }
                throw th;
            }
        } catch (FileNotFoundException e7) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e7.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e7.getMessage());
        return null;
    }

    private Drawable s(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i5 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f6774n.getPackageName() + "/" + i5;
            Drawable drawableK = k(str2);
            if (drawableK != null) {
                return drawableK;
            }
            Drawable drawableE = androidx.core.content.a.e(this.f6774n, i5);
            A(str2, drawableE);
            return drawableE;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableK2 = k(str);
            if (drawableK2 != null) {
                return drawableK2;
            }
            Drawable drawableQ = q(Uri.parse(str));
            A(str, drawableQ);
            return drawableQ;
        }
    }

    private Drawable t(Cursor cursor) {
        int i5 = this.f6783w;
        if (i5 == -1) {
            return null;
        }
        Drawable drawableS = s(cursor.getString(i5));
        return drawableS != null ? drawableS : p();
    }

    private Drawable u(Cursor cursor) {
        int i5 = this.f6784x;
        if (i5 == -1) {
            return null;
        }
        return s(cursor.getString(i5));
    }

    private static String w(Cursor cursor, int i5) {
        if (i5 == -1) {
            return null;
        }
        try {
            return cursor.getString(i5);
        } catch (Exception e5) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e5);
            return null;
        }
    }

    private void y(ImageView imageView, Drawable drawable, int i5) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i5);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void z(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    @Override // p085r0.a, r0.b.a
    public void a(Cursor cursor) {
        if (this.f6777q) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f6780t = cursor.getColumnIndex("suggest_text_1");
                this.f6781u = cursor.getColumnIndex("suggest_text_2");
                this.f6782v = cursor.getColumnIndex("suggest_text_2_url");
                this.f6783w = cursor.getColumnIndex("suggest_icon_1");
                this.f6784x = cursor.getColumnIndex("suggest_icon_2");
                this.f6785y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e5) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e5);
        }
    }

    @Override // p085r0.a, r0.b.a
    public CharSequence b(Cursor cursor) {
        String strO;
        String strO2;
        if (cursor == null) {
            return null;
        }
        String strO3 = o(cursor, "suggest_intent_query");
        if (strO3 != null) {
            return strO3;
        }
        if (this.f6773m.shouldRewriteQueryFromData() && (strO2 = o(cursor, "suggest_intent_data")) != null) {
            return strO2;
        }
        if (!this.f6773m.shouldRewriteQueryFromText() || (strO = o(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strO;
    }

    @Override // r0.b.a
    public Cursor c(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f6772l.getVisibility() == 0 && this.f6772l.getWindowVisibility() == 0) {
            try {
                Cursor cursorV = v(this.f6773m, string, 50);
                if (cursorV != null) {
                    cursorV.getCount();
                    return cursorV;
                }
            } catch (RuntimeException e5) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e5);
            }
        }
        return null;
    }

    @Override // p085r0.a
    public void e(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i5 = this.f6785y;
        int i6 = i5 != -1 ? cursor.getInt(i5) : 0;
        if (aVar.f6786a != null) {
            z(aVar.f6786a, w(cursor, this.f6780t));
        }
        if (aVar.f6787b != null) {
            String strW = w(cursor, this.f6782v);
            CharSequence charSequenceL = strW != null ? l(strW) : w(cursor, this.f6781u);
            if (TextUtils.isEmpty(charSequenceL)) {
                TextView textView = aVar.f6786a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f6786a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f6786a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f6786a.setMaxLines(1);
                }
            }
            z(aVar.f6787b, charSequenceL);
        }
        ImageView imageView = aVar.f6788c;
        if (imageView != null) {
            y(imageView, t(cursor), 4);
        }
        ImageView imageView2 = aVar.f6789d;
        if (imageView2 != null) {
            y(imageView2, u(cursor), 8);
        }
        int i7 = this.f6778r;
        if (i7 != 2 && (i7 != 1 || (i6 & 1) == 0)) {
            aVar.f6790e.setVisibility(8);
            return;
        }
        aVar.f6790e.setVisibility(0);
        aVar.f6790e.setTag(aVar.f6786a.getText());
        aVar.f6790e.setOnClickListener(this);
    }

    @Override // p085r0.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i5, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i5, view, viewGroup);
        } catch (RuntimeException e5) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e5);
            View viewG = g(this.f6774n, d(), viewGroup);
            if (viewG != null) {
                ((a) viewG.getTag()).f6786a.setText(e5.toString());
            }
            return viewG;
        }
    }

    @Override // p085r0.a, android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i5, view, viewGroup);
        } catch (RuntimeException e5) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e5);
            View viewH = h(this.f6774n, d(), viewGroup);
            if (viewH != null) {
                ((a) viewH.getTag()).f6786a.setText(e5.toString());
            }
            return viewH;
        }
    }

    @Override // p085r0.c, p085r0.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewH = super.h(context, cursor, viewGroup);
        viewH.setTag(new a(viewH));
        ((ImageView) viewH.findViewById(R$id.edit_query)).setImageResource(this.f6776p);
        return viewH;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        B(d());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        B(d());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f6772l.U((CharSequence) tag);
        }
    }

    Drawable r(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f6774n.getPackageManager().getResourcesForApplication(authority);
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

    Cursor v(SearchableInfo searchableInfo, String str, int i5) {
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
        if (i5 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i5));
        }
        return this.f6774n.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public void x(int i5) {
        this.f6778r = i5;
    }
}
