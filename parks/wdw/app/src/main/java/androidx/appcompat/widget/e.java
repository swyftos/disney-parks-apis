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

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1743b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static e f1744c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y f1745a;

    class a implements y.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1746a = {i.e.abc_textfield_search_default_mtrl_alpha, i.e.abc_textfield_default_mtrl_alpha, i.e.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f1747b = {i.e.abc_ic_commit_search_api_mtrl_alpha, i.e.abc_seekbar_tick_mark_material, i.e.abc_ic_menu_share_mtrl_alpha, i.e.abc_ic_menu_copy_mtrl_am_alpha, i.e.abc_ic_menu_cut_mtrl_alpha, i.e.abc_ic_menu_selectall_mtrl_alpha, i.e.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f1748c = {i.e.abc_textfield_activated_mtrl_alpha, i.e.abc_textfield_search_activated_mtrl_alpha, i.e.abc_cab_background_top_mtrl_alpha, i.e.abc_text_cursor_material, i.e.abc_text_select_handle_left_mtrl, i.e.abc_text_select_handle_middle_mtrl, i.e.abc_text_select_handle_right_mtrl};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f1749d = {i.e.abc_popup_background_mtrl_mult, i.e.abc_cab_background_internal_bg, i.e.abc_menu_hardkey_panel_mtrl_mult};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f1750e = {i.e.abc_tab_indicator_material, i.e.abc_textfield_search_material};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f1751f = {i.e.abc_btn_check_material, i.e.abc_btn_radio_material, i.e.abc_btn_check_material_anim, i.e.abc_btn_radio_material_anim};

        a() {
        }

        private boolean f(int[] iArr, int i6) {
            for (int i7 : iArr) {
                if (i7 == i6) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i6) {
            int iC = c0.c(context, i.a.colorControlHighlight);
            return new ColorStateList(new int[][]{c0.f1728b, c0.f1731e, c0.f1729c, c0.f1735i}, new int[]{c0.b(context, i.a.colorButtonNormal), m4.d.h(iC, i6), m4.d.h(iC, i6), i6});
        }

        private ColorStateList i(Context context) {
            return h(context, c0.c(context, i.a.colorAccent));
        }

        private ColorStateList j(Context context) {
            return h(context, c0.c(context, i.a.colorButtonNormal));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = c0.e(context, i.a.colorSwitchThumbNormal);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = c0.f1728b;
                iArr2[0] = c0.b(context, i.a.colorSwitchThumbNormal);
                iArr[1] = c0.f1732f;
                iArr2[1] = c0.c(context, i.a.colorControlActivated);
                iArr[2] = c0.f1735i;
                iArr2[2] = c0.c(context, i.a.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = c0.f1728b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = c0.f1732f;
                iArr2[1] = c0.c(context, i.a.colorControlActivated);
                iArr[2] = c0.f1735i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(y yVar, Context context, int i6) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i6);
            Drawable drawableI = yVar.i(context, i.e.abc_star_black_48dp);
            Drawable drawableI2 = yVar.i(context, i.e.abc_star_half_black_48dp);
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

        private void m(Drawable drawable, int i6, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = e.f1743b;
            }
            drawableMutate.setColorFilter(e.e(i6, mode));
        }

        @Override // androidx.appcompat.widget.y.c
        public Drawable a(y yVar, Context context, int i6) {
            if (i6 == i.e.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{yVar.i(context, i.e.abc_cab_background_internal_bg), yVar.i(context, i.e.abc_cab_background_top_mtrl_alpha)});
            }
            if (i6 == i.e.abc_ratingbar_material) {
                return l(yVar, context, i.d.abc_star_big);
            }
            if (i6 == i.e.abc_ratingbar_indicator_material) {
                return l(yVar, context, i.d.abc_star_medium);
            }
            if (i6 == i.e.abc_ratingbar_small_material) {
                return l(yVar, context, i.d.abc_star_small);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.y.c
        public ColorStateList b(Context context, int i6) {
            if (i6 == i.e.abc_edit_text_material) {
                return j.a.a(context, i.c.abc_tint_edittext);
            }
            if (i6 == i.e.abc_switch_track_mtrl_alpha) {
                return j.a.a(context, i.c.abc_tint_switch_track);
            }
            if (i6 == i.e.abc_switch_thumb_material) {
                return k(context);
            }
            if (i6 == i.e.abc_btn_default_mtrl_shape) {
                return j(context);
            }
            if (i6 == i.e.abc_btn_borderless_material) {
                return g(context);
            }
            if (i6 == i.e.abc_btn_colored_material) {
                return i(context);
            }
            if (i6 == i.e.abc_spinner_mtrl_am_alpha || i6 == i.e.abc_spinner_textfield_background_material) {
                return j.a.a(context, i.c.abc_tint_spinner);
            }
            if (f(this.f1747b, i6)) {
                return c0.e(context, i.a.colorControlNormal);
            }
            if (f(this.f1750e, i6)) {
                return j.a.a(context, i.c.abc_tint_default);
            }
            if (f(this.f1751f, i6)) {
                return j.a.a(context, i.c.abc_tint_btn_checkable);
            }
            if (i6 == i.e.abc_seekbar_thumb_material) {
                return j.a.a(context, i.c.abc_tint_seek_thumb);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.y.c
        public PorterDuff.Mode c(int i6) {
            if (i6 == i.e.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.y.c
        public boolean d(Context context, int i6, Drawable drawable) {
            if (i6 == i.e.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), c0.c(context, i.a.colorControlNormal), e.f1743b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, i.a.colorControlNormal), e.f1743b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), c0.c(context, i.a.colorControlActivated), e.f1743b);
                return true;
            }
            if (i6 != i.e.abc_ratingbar_material && i6 != i.e.abc_ratingbar_indicator_material && i6 != i.e.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), c0.b(context, i.a.colorControlNormal), e.f1743b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, i.a.colorControlActivated), e.f1743b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), c0.c(context, i.a.colorControlActivated), e.f1743b);
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004b  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0060 A[RETURN] */
        @Override // androidx.appcompat.widget.y.c
        public boolean e(Context context, int i6, Drawable drawable) {
            int i7;
            boolean z5;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = e.f1743b;
            if (f(this.f1746a, i6)) {
                i7 = i.a.colorControlNormal;
            } else if (f(this.f1748c, i6)) {
                i7 = i.a.colorControlActivated;
            } else {
                if (!f(this.f1749d, i6)) {
                    if (i6 == i.e.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i7 = 16842800;
                        z5 = true;
                    } else {
                        if (i6 != i.e.abc_dialog_material_background) {
                            i7 = 0;
                            z5 = false;
                        }
                        iRound = -1;
                    }
                    if (z5) {
                        return false;
                    }
                    drawableMutate = drawable.mutate();
                    drawableMutate.setColorFilter(e.e(c0.c(context, i7), mode));
                    if (iRound != -1) {
                        drawableMutate.setAlpha(iRound);
                    }
                    return true;
                }
                mode = PorterDuff.Mode.MULTIPLY;
                i7 = 16842801;
            }
            z5 = true;
            iRound = -1;
            if (z5) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(e.e(c0.c(context, i7), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }
    }

    public static synchronized e b() {
        try {
            if (f1744c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1744c;
    }

    public static synchronized PorterDuffColorFilter e(int i6, PorterDuff.Mode mode) {
        return y.k(i6, mode);
    }

    public static synchronized void h() {
        if (f1744c == null) {
            e eVar = new e();
            f1744c = eVar;
            eVar.f1745a = y.g();
            f1744c.f1745a.t(new a());
        }
    }

    static void i(Drawable drawable, f0 f0Var, int[] iArr) {
        y.v(drawable, f0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i6) {
        return this.f1745a.i(context, i6);
    }

    synchronized Drawable d(Context context, int i6, boolean z5) {
        return this.f1745a.j(context, i6, z5);
    }

    synchronized ColorStateList f(Context context, int i6) {
        return this.f1745a.l(context, i6);
    }

    public synchronized void g(Context context) {
        this.f1745a.r(context);
    }
}
