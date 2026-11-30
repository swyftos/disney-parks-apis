package com.disney.wdpro.support.views;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class FontTextView extends AppCompatTextView {
    private static final int DLR_ICON_FONT;
    private static List<Integer> ICON_FONTS_LIST;
    private static final int SHDR_ICON_FONT;
    private List<Map<String, String>> fonts;
    private int index;
    private String path;
    private CharSequence text;
    private int textColor;
    private TextView.BufferType type;
    private Typeface typeface;

    static {
        int i = R.font.peptasia;
        DLR_ICON_FONT = i;
        int i2 = R.font.icomoon;
        SHDR_ICON_FONT = i2;
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        ICON_FONTS_LIST = arrayListNewArrayList;
        arrayListNewArrayList.add(Integer.valueOf(i));
        ICON_FONTS_LIST.add(Integer.valueOf(i2));
    }

    public FontTextView(Context context) {
        super(context);
        this.index = 0;
        initIcon(DLR_ICON_FONT);
    }

    public FontTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.index = 0;
        initIcon(DLR_ICON_FONT);
    }

    public FontTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.index = 0;
        initIcon(DLR_ICON_FONT);
    }

    private List<Map<String, String>> getData() {
        ArrayList arrayList = new ArrayList();
        XmlResourceParser xml = getResources().getXml(R.xml.shdr_font_resource);
        while (xml.getEventType() != 1) {
            try {
                if (xml.getEventType() == 2 && xml.getName().equals("string")) {
                    HashMap map = new HashMap();
                    String attributeValue = xml.getAttributeValue(null, "name");
                    map.put("id", xml.nextText());
                    map.put("text", attributeValue);
                    arrayList.add(map);
                }
                xml.next();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (XmlPullParserException e2) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }

    private void initIcon(int i) {
        this.fonts = getData();
        setTypeface(ResourcesCompat.getFont(getContext(), ICON_FONTS_LIST.get(0).intValue()));
    }

    private boolean isExist() {
        Iterator<Map<String, String>> it = this.fonts.iterator();
        while (it.hasNext()) {
            if (it.next().get("id").equalsIgnoreCase(getText().toString())) {
                return true;
            }
        }
        return false;
    }

    private void refreshTypeface() {
        this.index = 0;
        setTypeface(ResourcesCompat.getFont(getContext(), ICON_FONTS_LIST.get(0).intValue()));
        if (isExist()) {
            int i = this.index + 1;
            this.index = i;
            if (i == ICON_FONTS_LIST.size()) {
                this.index = 0;
                return;
            }
            setTextAppearance(getContext(), ICON_FONTS_LIST.get(this.index).intValue());
            setText(this.text, this.type);
            setTypeface(ResourcesCompat.getFont(getContext(), ICON_FONTS_LIST.get(this.index).intValue()));
            int i2 = this.textColor;
            if (i2 != 0) {
                setTextColor(i2);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        refreshTypeface();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.text = charSequence;
        this.type = bufferType;
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.textColor = i;
    }

    public void setTextFont(int i) {
        setText(i);
        refreshTypeface();
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        super.setTypeface(typeface);
        this.typeface = typeface;
    }
}
