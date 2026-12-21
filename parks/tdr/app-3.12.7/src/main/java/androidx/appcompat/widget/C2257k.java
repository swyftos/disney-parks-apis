package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$drawable;

/* JADX INFO: renamed from: androidx.appcompat.widget.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatDrawableManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2257k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f16446b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C2257k f16447c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private N f16448a;

    /* JADX INFO: renamed from: androidx.appcompat.widget.k$a */
    /* JADX INFO: compiled from: AppCompatDrawableManager.java */
    class a implements N.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f16449a = {R$drawable.abc_textfield_search_default_mtrl_alpha, R$drawable.abc_textfield_default_mtrl_alpha, R$drawable.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f16450b = {R$drawable.abc_ic_commit_search_api_mtrl_alpha, R$drawable.abc_seekbar_tick_mark_material, R$drawable.abc_ic_menu_share_mtrl_alpha, R$drawable.abc_ic_menu_copy_mtrl_am_alpha, R$drawable.abc_ic_menu_cut_mtrl_alpha, R$drawable.abc_ic_menu_selectall_mtrl_alpha, R$drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f16451c = {R$drawable.abc_textfield_activated_mtrl_alpha, R$drawable.abc_textfield_search_activated_mtrl_alpha, R$drawable.abc_cab_background_top_mtrl_alpha, R$drawable.abc_text_cursor_material, R$drawable.abc_text_select_handle_left_mtrl, R$drawable.abc_text_select_handle_middle_mtrl, R$drawable.abc_text_select_handle_right_mtrl};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f16452d = {R$drawable.abc_popup_background_mtrl_mult, R$drawable.abc_cab_background_internal_bg, R$drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f16453e = {R$drawable.abc_tab_indicator_material, R$drawable.abc_textfield_search_material};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f16454f = {R$drawable.abc_btn_check_material, R$drawable.abc_btn_radio_material, R$drawable.abc_btn_check_material_anim, R$drawable.abc_btn_radio_material_anim};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i10) {
            int iC = T.c(context, R$attr.colorControlHighlight);
            return new ColorStateList(new int[][]{T.f16262b, T.f16265e, T.f16263c, T.f16269i}, new int[]{T.b(context, R$attr.colorButtonNormal), p015b0.e.f(iC, i10), p015b0.e.f(iC, i10), i10});
        }

        private ColorStateList i(Context context) {
            return h(context, T.c(context, R$attr.colorAccent));
        }

        private ColorStateList j(Context context) {
            return h(context, T.c(context, R$attr.colorButtonNormal));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = T.e(context, R$attr.colorSwitchThumbNormal);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = T.f16262b;
                iArr2[0] = T.b(context, R$attr.colorSwitchThumbNormal);
                iArr[1] = T.f16266f;
                iArr2[1] = T.c(context, R$attr.colorControlActivated);
                iArr[2] = T.f16269i;
                iArr2[2] = T.c(context, R$attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = T.f16262b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = T.f16266f;
                iArr2[1] = T.c(context, R$attr.colorControlActivated);
                iArr[2] = T.f16269i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(N n10, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableI = n10.i(context, R$drawable.abc_star_black_48dp);
            Drawable drawableI2 = n10.i(context, R$drawable.abc_star_half_black_48dp);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            if (G.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = C2257k.f16446b;
            }
            drawable.setColorFilter(C2257k.e(i10, mode));
        }

        @Override // androidx.appcompat.widget.N.c
        public Drawable a(N n10, Context context, int i10) {
            if (i10 == R$drawable.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{n10.i(context, R$drawable.abc_cab_background_internal_bg), n10.i(context, R$drawable.abc_cab_background_top_mtrl_alpha)});
            }
            if (i10 == R$drawable.abc_ratingbar_material) {
                return l(n10, context, R$dimen.abc_star_big);
            }
            if (i10 == R$drawable.abc_ratingbar_indicator_material) {
                return l(n10, context, R$dimen.abc_star_medium);
            }
            if (i10 == R$drawable.abc_ratingbar_small_material) {
                return l(n10, context, R$dimen.abc_star_small);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.N.c
        public ColorStateList b(Context context, int i10) {
            if (i10 == R$drawable.abc_edit_text_material) {
                return p053e.a.a(context, R$color.abc_tint_edittext);
            }
            if (i10 == R$drawable.abc_switch_track_mtrl_alpha) {
                return p053e.a.a(context, R$color.abc_tint_switch_track);
            }
            if (i10 == R$drawable.abc_switch_thumb_material) {
                return k(context);
            }
            if (i10 == R$drawable.abc_btn_default_mtrl_shape) {
                return j(context);
            }
            if (i10 == R$drawable.abc_btn_borderless_material) {
                return g(context);
            }
            if (i10 == R$drawable.abc_btn_colored_material) {
                return i(context);
            }
            if (i10 == R$drawable.abc_spinner_mtrl_am_alpha || i10 == R$drawable.abc_spinner_textfield_background_material) {
                return p053e.a.a(context, R$color.abc_tint_spinner);
            }
            if (f(this.f16450b, i10)) {
                return T.e(context, R$attr.colorControlNormal);
            }
            if (f(this.f16453e, i10)) {
                return p053e.a.a(context, R$color.abc_tint_default);
            }
            if (f(this.f16454f, i10)) {
                return p053e.a.a(context, R$color.abc_tint_btn_checkable);
            }
            if (i10 == R$drawable.abc_seekbar_thumb_material) {
                return p053e.a.a(context, R$color.abc_tint_seek_thumb);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004b  */
        /* JADX WARN: Code duplicated, block: B:24:0x0051  */
        /* JADX WARN: Code duplicated, block: B:27:0x0062  */
        /* JADX WARN: Code duplicated, block: B:29:0x0066 A[RETURN] */
        @Override // androidx.appcompat.widget.N.c
        public boolean c(Context context, int i10, Drawable drawable) {
            int i11;
            boolean z10;
            int iRound;
            PorterDuff.Mode mode = C2257k.f16446b;
            if (f(this.f16449a, i10)) {
                i11 = R$attr.colorControlNormal;
            } else if (f(this.f16451c, i10)) {
                i11 = R$attr.colorControlActivated;
            } else {
                if (!f(this.f16452d, i10)) {
                    if (i10 == R$drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i11 = 16842800;
                        z10 = true;
                    } else {
                        if (i10 != R$drawable.abc_dialog_material_background) {
                            i11 = 0;
                            z10 = false;
                        }
                        iRound = -1;
                    }
                    if (z10) {
                        return false;
                    }
                    if (G.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(C2257k.e(T.c(context, i11), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    return true;
                }
                mode = PorterDuff.Mode.MULTIPLY;
                i11 = 16842801;
            }
            z10 = true;
            iRound = -1;
            if (z10) {
                return false;
            }
            if (G.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setColorFilter(C2257k.e(T.c(context, i11), mode));
            if (iRound != -1) {
                drawable.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.N.c
        public PorterDuff.Mode d(int i10) {
            if (i10 == R$drawable.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.N.c
        public boolean e(Context context, int i10, Drawable drawable) {
            if (i10 == R$drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), T.c(context, R$attr.colorControlNormal), C2257k.f16446b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), T.c(context, R$attr.colorControlNormal), C2257k.f16446b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), T.c(context, R$attr.colorControlActivated), C2257k.f16446b);
                return true;
            }
            if (i10 != R$drawable.abc_ratingbar_material && i10 != R$drawable.abc_ratingbar_indicator_material && i10 != R$drawable.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), T.b(context, R$attr.colorControlNormal), C2257k.f16446b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), T.c(context, R$attr.colorControlActivated), C2257k.f16446b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), T.c(context, R$attr.colorControlActivated), C2257k.f16446b);
            return true;
        }
    }

    public static synchronized C2257k b() {
        try {
            if (f16447c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16447c;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        return N.k(i10, mode);
    }

    public static synchronized void h() {
        if (f16447c == null) {
            C2257k c2257k = new C2257k();
            f16447c = c2257k;
            c2257k.f16448a = N.g();
            f16447c.f16448a.t(new a());
        }
    }

    static void i(Drawable drawable, W w10, int[] iArr) {
        N.v(drawable, w10, iArr);
    }

    public synchronized Drawable c(Context context, int i10) {
        return this.f16448a.i(context, i10);
    }

    synchronized Drawable d(Context context, int i10, boolean z10) {
        return this.f16448a.j(context, i10, z10);
    }

    synchronized ColorStateList f(Context context, int i10) {
        return this.f16448a.l(context, i10);
    }

    public synchronized void g(Context context) {
        this.f16448a.r(context);
    }
}
