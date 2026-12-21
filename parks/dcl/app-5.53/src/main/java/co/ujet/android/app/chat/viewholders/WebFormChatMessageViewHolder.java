package co.ujet.android.app.chat.viewholders;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.app.chat.ChatAdapter;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.commons.domain.chat.WebForm;
import co.ujet.android.commons.domain.chat.message.WebFormChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.commons.extensions.ImageViewExtensionsKt;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.BorderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.FontStyle;
import co.ujet.android.modulemanager.common.ui.domain.FormCardStyle;
import co.ujet.android.modulemanager.common.ui.domain.ImageStyle;
import co.ujet.android.modulemanager.common.ui.domain.TextStyle;
import co.ujet.android.modulemanager.common.ui.domain.TimeStampStyle;
import co.ujet.android.ui.R;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.util.StyleUtil;
import com.google.android.material.imageview.ShapeableImageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/WebFormChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/ChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nWebFormChatMessageViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebFormChatMessageViewHolder.kt\nco/ujet/android/app/chat/viewholders/WebFormChatMessageViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
public final class WebFormChatMessageViewHolder extends ChatMessageViewHolder {
    public final View f;
    public final ShapeableImageView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final FormCardStyle l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebFormChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        ChatStyles chatStyles;
        super(chatAdapterInteractor, fragmentActivity, ujetStyle, BaseChatMessageViewHolder.Companion.a((Context) fragmentActivity, viewGroup, R.layout.ujet_view_chat_web_form));
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.card_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.card_layout)");
        this.f = viewFindViewById;
        ShapeableImageView shapeableImageViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.image);
        Intrinsics.checkNotNullExpressionValue(shapeableImageViewFindViewById, "itemView.findViewById(co…et.android.ui.R.id.image)");
        this.g = shapeableImageViewFindViewById;
        View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(co…et.android.ui.R.id.title)");
        this.h = (TextView) viewFindViewById2;
        View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(co…android.ui.R.id.subtitle)");
        this.i = (TextView) viewFindViewById3;
        View viewFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(co…t.android.ui.R.id.status)");
        this.j = (TextView) viewFindViewById4;
        View viewFindViewById5 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.dot_separator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "itemView.findViewById(R.id.dot_separator)");
        this.k = (TextView) viewFindViewById5;
        UjetStylesOptions ujetStylesOptions = this.b.v;
        this.l = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getFormCard();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:108:0x0203  */
    /* JADX WARN: Code duplicated, block: B:110:0x0207  */
    /* JADX WARN: Code duplicated, block: B:111:0x020e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0228  */
    /* JADX WARN: Code duplicated, block: B:124:0x022c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0252  */
    /* JADX WARN: Code duplicated, block: B:140:0x0256  */
    /* JADX WARN: Code duplicated, block: B:152:0x0279  */
    /* JADX WARN: Code duplicated, block: B:154:0x027d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0288  */
    /* JADX WARN: Code duplicated, block: B:168:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:186:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:200:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:202:0x0302  */
    /* JADX WARN: Code duplicated, block: B:214:0x0325  */
    /* JADX WARN: Code duplicated, block: B:216:0x0329  */
    /* JADX WARN: Code duplicated, block: B:219:0x0334  */
    /* JADX WARN: Code duplicated, block: B:227:0x0352  */
    /* JADX WARN: Code duplicated, block: B:230:0x0378  */
    /* JADX WARN: Code duplicated, block: B:231:0x037d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0385  */
    /* JADX WARN: Code duplicated, block: B:237:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:239:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:243:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:247:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:46:0x013b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0140  */
    /* JADX WARN: Code duplicated, block: B:50:0x0148  */
    /* JADX WARN: Code duplicated, block: B:52:0x0150  */
    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:58:0x0161  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169  */
    /* JADX WARN: Code duplicated, block: B:62:0x016e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0182  */
    /* JADX WARN: Code duplicated, block: B:71:0x018a  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d5  */
    public final void a(final WebFormChatMessage webFormChatMessage) {
        String str;
        FormCardStyle formCardStyle;
        String backgroundColor;
        int colorResIdByName;
        FormCardStyle formCardStyle2;
        String strValueOf;
        FormCardStyle formCardStyle3;
        BorderStyle border;
        FormCardStyle formCardStyle4;
        String color;
        FormCardStyle formCardStyle5;
        BorderStyle border2;
        String image;
        boolean z;
        FormCardStyle formCardStyle6;
        FormCardStyle formCardStyle7;
        String style;
        String str2;
        FontStyle font;
        FormCardStyle formCardStyle8;
        FormCardStyle formCardStyle9;
        String str3;
        FontStyle font2;
        FormCardStyle formCardStyle10;
        FormCardStyle formCardStyle11;
        Integer num;
        FontStyle font3;
        FormCardStyle formCardStyle12;
        FormCardStyle formCardStyle13;
        String colorReference;
        FontStyle font4;
        FormCardStyle formCardStyle14;
        FormCardStyle formCardStyle15;
        String str4;
        FontStyle font5;
        FormCardStyle formCardStyle16;
        FormCardStyle formCardStyle17;
        String str5;
        FontStyle font6;
        FormCardStyle formCardStyle18;
        FormCardStyle formCardStyle19;
        Integer num2;
        FontStyle font7;
        FormCardStyle formCardStyle20;
        FormCardStyle formCardStyle21;
        String colorReference2;
        FontStyle font8;
        UjetStylesOptions ujetStylesOptions;
        FontStyle font9;
        UjetViewStyler ujetViewStyler;
        String colorReference3;
        int colorResIdByName2;
        String title;
        ChatStyles chatStyles;
        TimeStampStyle timeStamps;
        TextStyle subtitle;
        FontStyle font10;
        TextStyle subtitle2;
        FontStyle font11;
        TextStyle subtitle3;
        FontStyle font12;
        TextStyle subtitle4;
        FontStyle font13;
        TextStyle title2;
        FontStyle font14;
        TextStyle title3;
        FontStyle font15;
        TextStyle title4;
        FontStyle font16;
        TextStyle title5;
        FontStyle font17;
        FormCardStyle formCardStyle22;
        float fIntValue;
        int iDpToPx;
        BorderStyle border3;
        Integer width;
        BorderStyle border4;
        ImageStyle image2;
        Integer height;
        String cornerRadius;
        Intrinsics.checkNotNullParameter(webFormChatMessage, "message");
        WebForm webForm = webFormChatMessage.getWebForm();
        webForm.getSmartActionId();
        this.h.setText(webForm.getTitle());
        this.i.setText(webForm.getSubtitle());
        this.g.setVisibility(8);
        TextView textView = this.i;
        String subtitle5 = webForm.getSubtitle();
        textView.setVisibility((subtitle5 == null || subtitle5.length() == 0) ? 8 : 0);
        TextView textView2 = this.h;
        String title6 = webForm.getTitle();
        textView2.setVisibility((title6 == null || title6.length() == 0) ? 8 : 0);
        String status = webForm.getStatus();
        if (Intrinsics.areEqual(status, "")) {
            this.k.setVisibility(8);
        } else {
            this.k.setVisibility(0);
        }
        this.j.setText(status);
        this.h.setTextColor(getE().getColorPrimary());
        UjetViewStyler.stylePrimaryText(getE(), this.i);
        this.h.setTextSize(getE().pxToSp(16.0f));
        this.i.setTextSize(getE().pxToSp(14.0f));
        Context d = getD();
        FormCardStyle formCardStyle23 = this.l;
        float fDpToPx = DesignUtil.dpToPx(d, (formCardStyle23 == null || (cornerRadius = formCardStyle23.getCornerRadius()) == null) ? 10 : Integer.parseInt(cornerRadius));
        UjetStyle ujetStyle = this.e;
        FormCardStyle formCardStyle24 = this.l;
        int iDpToPx2 = (int) ujetStyle.dpToPx((formCardStyle24 == null || (image2 = formCardStyle24.getImage()) == null || (height = image2.getHeight()) == null) ? 90 : height.intValue());
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        styleUtil.applyCornerRadiusToImageView(this.g, fDpToPx);
        String image3 = webForm.getImage();
        int identifier = image3 != null ? d.getResources().getIdentifier(image3, "drawable", d.getPackageName()) : 0;
        this.g.setImageDrawable(null);
        if (identifier == 0) {
            if (image3 != null) {
                this.g.setVisibility(0);
                str = null;
                ImageViewExtensionsKt.loadRemoteImage$default(this.g, image3, 0.0f, null, new Function0<Unit>() { // from class: co.ujet.android.app.chat.viewholders.WebFormChatMessageViewHolder$applyCustomStyles$2
                    {
                        super(0);
                    }

                    public final Object invoke() {
                        this.a.g.setVisibility(8);
                        return Unit.INSTANCE;
                    }
                }, 6, null);
            }
            this.g.setLayoutParams(new ConstraintLayout.LayoutParams(-1, iDpToPx2));
            formCardStyle = this.l;
            if (formCardStyle != null) {
                backgroundColor = formCardStyle.getBackgroundColor();
            } else {
                backgroundColor = str;
            }
            colorResIdByName = styleUtil.getColorResIdByName(d, backgroundColor);
            if (colorResIdByName == 0) {
                if (this.e.isDarkModeEnabled()) {
                    colorResIdByName = R.color.ujet_content_card_background_color_dark;
                } else {
                    colorResIdByName = R.color.ujet_content_card_background_color;
                }
            }
            View view = this.f;
            formCardStyle2 = this.l;
            if (formCardStyle2 != null || (strValueOf = formCardStyle2.getCornerRadius()) == null) {
                strValueOf = String.valueOf(10);
            }
            formCardStyle3 = this.l;
            if (formCardStyle3 != null) {
                border = formCardStyle3.getBorder();
            } else {
                border = str;
            }
            styleUtil.updateBackgroundStyle(view, colorResIdByName, strValueOf, border);
            formCardStyle4 = this.l;
            if (formCardStyle4 != null || (border4 = formCardStyle4.getBorder()) == null) {
                color = str;
            } else {
                color = border4.getColor();
            }
            if (styleUtil.getColorResIdByName(d, color) != 0) {
                UjetStyle ujetStyle2 = this.e;
                formCardStyle22 = this.l;
                if (formCardStyle22 != null || (border3 = formCardStyle22.getBorder()) == null || (width = border3.getWidth()) == null) {
                    fIntValue = 0.0f;
                } else {
                    fIntValue = width.intValue();
                }
                iDpToPx = (int) ujetStyle2.dpToPx(fIntValue);
                if (iDpToPx != 0) {
                    styleUtil.applyCornerRadiusToImageView(this.g, fDpToPx - (iDpToPx / 2.0f));
                }
            }
            UjetStyle ujetStyle3 = this.e;
            formCardStyle5 = this.l;
            if (formCardStyle5 != null) {
                border2 = formCardStyle5.getBorder();
            } else {
                border2 = str;
            }
            View view2 = this.f;
            image = webForm.getImage();
            if (image != null || image.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            styleUtil.applyPaddingToCardLayout(d, fDpToPx, ujetStyle3, border2, view2, z);
            TextView textView3 = this.h;
            formCardStyle6 = this.l;
            if (formCardStyle6 != null || (title5 = formCardStyle6.getTitle()) == null || (font17 = title5.getFont()) == null || (value = font17.getStyle()) == null) {
                formCardStyle7 = this.l;
                if (formCardStyle7 != null || (font = formCardStyle7.getFont()) == null) {
                    style = str;
                } else {
                    style = font.getStyle();
                }
                if (style == null) {
                    String value = FontStyle.Style.BOLD.getValue();
                    str2 = value;
                } else {
                    str2 = style;
                }
            } else {
                str2 = value;
            }
            formCardStyle8 = this.l;
            if (formCardStyle8 != null || (title4 = formCardStyle8.getTitle()) == null || (font16 = title4.getFont()) == null || (family = font16.getFamily()) == null) {
                formCardStyle9 = this.l;
                if (formCardStyle9 != null || (font2 = formCardStyle9.getFont()) == null) {
                    str3 = str;
                } else {
                    String family = font2.getFamily();
                    str3 = family;
                }
            } else {
                str3 = family;
            }
            formCardStyle10 = this.l;
            if (formCardStyle10 != null || (title3 = formCardStyle10.getTitle()) == null || (font15 = title3.getFont()) == null || (size = font15.getSize()) == null) {
                formCardStyle11 = this.l;
                if (formCardStyle11 != null || (font3 = formCardStyle11.getFont()) == null) {
                    num = str;
                } else {
                    Integer size = font3.getSize();
                    num = size;
                }
            } else {
                num = size;
            }
            formCardStyle12 = this.l;
            if (formCardStyle12 != null || (title2 = formCardStyle12.getTitle()) == null || (font14 = title2.getFont()) == null || (colorReference = font14.getColorReference()) == null) {
                formCardStyle13 = this.l;
                if (formCardStyle13 != null || (font4 = formCardStyle13.getFont()) == null) {
                    colorReference = str;
                } else {
                    colorReference = font4.getColorReference();
                }
            }
            styleUtil.updateFontStyle(d, textView3, str2, str3, num, colorReference, this.e);
            TextView textView4 = this.i;
            formCardStyle14 = this.l;
            if (formCardStyle14 != null || (subtitle4 = formCardStyle14.getSubtitle()) == null || (font13 = subtitle4.getFont()) == null || (style = font13.getStyle()) == null) {
                formCardStyle15 = this.l;
                if (formCardStyle15 != null || (font5 = formCardStyle15.getFont()) == null) {
                    str4 = str;
                } else {
                    String style2 = font5.getStyle();
                    str4 = style2;
                }
            } else {
                str4 = style2;
            }
            formCardStyle16 = this.l;
            if (formCardStyle16 != null || (subtitle3 = formCardStyle16.getSubtitle()) == null || (font12 = subtitle3.getFont()) == null || (family = font12.getFamily()) == null) {
                formCardStyle17 = this.l;
                if (formCardStyle17 != null || (font6 = formCardStyle17.getFont()) == null) {
                    str5 = str;
                } else {
                    String family2 = font6.getFamily();
                    str5 = family2;
                }
            } else {
                str5 = family2;
            }
            formCardStyle18 = this.l;
            if (formCardStyle18 != null || (subtitle2 = formCardStyle18.getSubtitle()) == null || (font11 = subtitle2.getFont()) == null || (size = font11.getSize()) == null) {
                formCardStyle19 = this.l;
                if (formCardStyle19 != null || (font7 = formCardStyle19.getFont()) == null) {
                    num2 = str;
                } else {
                    Integer size2 = font7.getSize();
                    num2 = size2;
                }
            } else {
                num2 = size2;
            }
            formCardStyle20 = this.l;
            if (formCardStyle20 != null || (subtitle = formCardStyle20.getSubtitle()) == null || (font10 = subtitle.getFont()) == null || (colorReference2 = font10.getColorReference()) == null) {
                formCardStyle21 = this.l;
                if (formCardStyle21 != null || (font8 = formCardStyle21.getFont()) == null) {
                    colorReference2 = str;
                } else {
                    colorReference2 = font8.getColorReference();
                }
            }
            styleUtil.updateFontStyle(d, textView4, str4, str5, num2, colorReference2, this.e);
            ujetStylesOptions = this.b.v;
            if (ujetStylesOptions != null || (chatStyles = ujetStylesOptions.getChatStyles()) == null || (timeStamps = chatStyles.getTimeStamps()) == null) {
                font9 = str;
            } else {
                font9 = timeStamps.getFont();
            }
            ujetViewStyler = UjetViewStyler.INSTANCE;
            ujetViewStyler.styleTertiaryText(this.e, this.j);
            UjetViewStyler.overrideTypeface(this.e, this.j);
            styleUtil.updateFontStyle(this.d, this.j, font9, this.e);
            ujetViewStyler.styleTertiaryText(this.e, this.k);
            Context context = this.d;
            if (font9 != null) {
                colorReference3 = font9.getColorReference();
            } else {
                colorReference3 = str;
            }
            colorResIdByName2 = styleUtil.getColorResIdByName(context, colorReference3);
            if (colorResIdByName2 != 0) {
                this.k.setTextColor(ContextCompat.getColor(this.d, colorResIdByName2));
            }
            this.f.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.viewholders.WebFormChatMessageViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    WebFormChatMessageViewHolder.a(this.f$0, webFormChatMessage, view3);
                }
            });
            View view3 = ((RecyclerView.ViewHolder) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            a(view3, (ChatMessage) webFormChatMessage, true);
            if (webForm.getIsCompleted()) {
                if (Color.alpha(this.h.getCurrentTextColor()) > 128) {
                    TextView textView5 = this.h;
                    textView5.setTextColor(ujetViewStyler.getDisabledColor(textView5.getCurrentTextColor()));
                    TextView textView6 = this.i;
                    textView6.setTextColor(ujetViewStyler.getDisabledColor(textView6.getCurrentTextColor()));
                }
                this.f.setClickable(false);
            }
            View view4 = this.f;
            String string = getD().getString(co.ujet.android.R.string.ujet_chat_form_card_accessibility);
            title = webForm.getTitle();
            if (title == null) {
                title = "";
            }
            String subtitle6 = webForm.getSubtitle();
            String str6 = subtitle6 != null ? subtitle6 : "";
            view4.setContentDescription(string + ". " + title + ".  " + str6 + ". " + webForm.getStatus());
        }
        this.g.setVisibility(0);
        this.g.setImageDrawable(ContextCompat.getDrawable(d, identifier));
        str = null;
        this.g.setLayoutParams(new ConstraintLayout.LayoutParams(-1, iDpToPx2));
        formCardStyle = this.l;
        if (formCardStyle != null) {
            backgroundColor = formCardStyle.getBackgroundColor();
        } else {
            backgroundColor = str;
        }
        colorResIdByName = styleUtil.getColorResIdByName(d, backgroundColor);
        if (colorResIdByName == 0) {
            if (this.e.isDarkModeEnabled()) {
                colorResIdByName = R.color.ujet_content_card_background_color_dark;
            } else {
                colorResIdByName = R.color.ujet_content_card_background_color;
            }
        }
        View view5 = this.f;
        formCardStyle2 = this.l;
        if (formCardStyle2 != null) {
            strValueOf = String.valueOf(10);
        } else {
            strValueOf = String.valueOf(10);
        }
        formCardStyle3 = this.l;
        if (formCardStyle3 != null) {
            border = formCardStyle3.getBorder();
        } else {
            border = str;
        }
        styleUtil.updateBackgroundStyle(view5, colorResIdByName, strValueOf, border);
        formCardStyle4 = this.l;
        if (formCardStyle4 != null) {
            color = str;
        } else {
            color = str;
        }
        if (styleUtil.getColorResIdByName(d, color) != 0) {
            UjetStyle ujetStyle4 = this.e;
            formCardStyle22 = this.l;
            if (formCardStyle22 != null) {
                fIntValue = 0.0f;
            } else {
                fIntValue = 0.0f;
            }
            iDpToPx = (int) ujetStyle4.dpToPx(fIntValue);
            if (iDpToPx != 0) {
                styleUtil.applyCornerRadiusToImageView(this.g, fDpToPx - (iDpToPx / 2.0f));
            }
        }
        UjetStyle ujetStyle5 = this.e;
        formCardStyle5 = this.l;
        if (formCardStyle5 != null) {
            border2 = formCardStyle5.getBorder();
        } else {
            border2 = str;
        }
        View view6 = this.f;
        image = webForm.getImage();
        if (image != null) {
            z = true;
        } else {
            z = true;
        }
        styleUtil.applyPaddingToCardLayout(d, fDpToPx, ujetStyle5, border2, view6, z);
        TextView textView7 = this.h;
        formCardStyle6 = this.l;
        if (formCardStyle6 != null) {
            formCardStyle7 = this.l;
            if (formCardStyle7 != null) {
                style = str;
            } else {
                style = str;
            }
            if (style == null) {
                String value2 = FontStyle.Style.BOLD.getValue();
                str2 = value2;
            } else {
                str2 = style;
            }
        } else {
            formCardStyle7 = this.l;
            if (formCardStyle7 != null) {
                style = str;
            } else {
                style = str;
            }
            if (style == null) {
                String value3 = FontStyle.Style.BOLD.getValue();
                str2 = value3;
            } else {
                str2 = style;
            }
        }
        formCardStyle8 = this.l;
        if (formCardStyle8 != null) {
            formCardStyle9 = this.l;
            if (formCardStyle9 != null) {
            }
            str3 = str;
        } else {
            formCardStyle9 = this.l;
            if (formCardStyle9 != null) {
            }
            str3 = str;
        }
        formCardStyle10 = this.l;
        if (formCardStyle10 != null) {
            formCardStyle11 = this.l;
            if (formCardStyle11 != null) {
            }
            num = str;
        } else {
            formCardStyle11 = this.l;
            if (formCardStyle11 != null) {
            }
            num = str;
        }
        formCardStyle12 = this.l;
        if (formCardStyle12 != null) {
            formCardStyle13 = this.l;
            if (formCardStyle13 != null) {
                colorReference = str;
            } else {
                colorReference = str;
            }
        } else {
            formCardStyle13 = this.l;
            if (formCardStyle13 != null) {
                colorReference = str;
            } else {
                colorReference = str;
            }
        }
        styleUtil.updateFontStyle(d, textView7, str2, str3, num, colorReference, this.e);
        TextView textView8 = this.i;
        formCardStyle14 = this.l;
        if (formCardStyle14 != null) {
            formCardStyle15 = this.l;
            if (formCardStyle15 != null) {
            }
            str4 = str;
        } else {
            formCardStyle15 = this.l;
            if (formCardStyle15 != null) {
            }
            str4 = str;
        }
        formCardStyle16 = this.l;
        if (formCardStyle16 != null) {
            formCardStyle17 = this.l;
            if (formCardStyle17 != null) {
            }
            str5 = str;
        } else {
            formCardStyle17 = this.l;
            if (formCardStyle17 != null) {
            }
            str5 = str;
        }
        formCardStyle18 = this.l;
        if (formCardStyle18 != null) {
            formCardStyle19 = this.l;
            if (formCardStyle19 != null) {
            }
            num2 = str;
        } else {
            formCardStyle19 = this.l;
            if (formCardStyle19 != null) {
            }
            num2 = str;
        }
        formCardStyle20 = this.l;
        if (formCardStyle20 != null) {
            formCardStyle21 = this.l;
            if (formCardStyle21 != null) {
                colorReference2 = str;
            } else {
                colorReference2 = str;
            }
        } else {
            formCardStyle21 = this.l;
            if (formCardStyle21 != null) {
                colorReference2 = str;
            } else {
                colorReference2 = str;
            }
        }
        styleUtil.updateFontStyle(d, textView8, str4, str5, num2, colorReference2, this.e);
        ujetStylesOptions = this.b.v;
        if (ujetStylesOptions != null) {
            font9 = str;
        } else {
            font9 = str;
        }
        ujetViewStyler = UjetViewStyler.INSTANCE;
        ujetViewStyler.styleTertiaryText(this.e, this.j);
        UjetViewStyler.overrideTypeface(this.e, this.j);
        styleUtil.updateFontStyle(this.d, this.j, font9, this.e);
        ujetViewStyler.styleTertiaryText(this.e, this.k);
        Context context2 = this.d;
        if (font9 != null) {
            colorReference3 = font9.getColorReference();
        } else {
            colorReference3 = str;
        }
        colorResIdByName2 = styleUtil.getColorResIdByName(context2, colorReference3);
        if (colorResIdByName2 != 0) {
            this.k.setTextColor(ContextCompat.getColor(this.d, colorResIdByName2));
        }
        this.f.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.viewholders.WebFormChatMessageViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                WebFormChatMessageViewHolder.a(this.f$0, webFormChatMessage, view7);
            }
        });
        View view7 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view7, "itemView");
        a(view7, (ChatMessage) webFormChatMessage, true);
        if (webForm.getIsCompleted()) {
            if (Color.alpha(this.h.getCurrentTextColor()) > 128) {
                TextView textView9 = this.h;
                textView9.setTextColor(ujetViewStyler.getDisabledColor(textView9.getCurrentTextColor()));
                TextView textView10 = this.i;
                textView10.setTextColor(ujetViewStyler.getDisabledColor(textView10.getCurrentTextColor()));
            }
            this.f.setClickable(false);
        }
        View view8 = this.f;
        String string2 = getD().getString(co.ujet.android.R.string.ujet_chat_form_card_accessibility);
        title = webForm.getTitle();
        if (title == null) {
            title = "";
        }
        String subtitle7 = webForm.getSubtitle();
        if (subtitle7 != null) {
        }
        view8.setContentDescription(string2 + ". " + title + ".  " + str6 + ". " + webForm.getStatus());
    }

    public static final void a(WebFormChatMessageViewHolder webFormChatMessageViewHolder, WebFormChatMessage webFormChatMessage, View view) {
        Intrinsics.checkNotNullParameter(webFormChatMessageViewHolder, "this$0");
        Intrinsics.checkNotNullParameter(webFormChatMessage, "$message");
        ChatAdapter.ChatItemClickListener e = webFormChatMessageViewHolder.a.getE();
        if (e != null) {
            e.a(webFormChatMessage, webFormChatMessageViewHolder.getAdapterPosition());
        }
    }
}
