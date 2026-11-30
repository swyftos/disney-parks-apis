package am;

import vk.e;

/* JADX INFO: loaded from: classes33.dex */
public class c {

    public interface a {
        public static final int BODY_TYPE = 1;
        public static final int SEPARRATOR_TYPE = 0;

        int getCount();

        int getSectionType();
    }

    public static int a(int i, a aVar) {
        if (aVar.getSectionType() != 1) {
            return 0;
        }
        int i2 = i - 1;
        int i3 = i + 1;
        int sectionType = i2 >= 0 ? aVar.getSectionType() : 0;
        int sectionType2 = i3 < aVar.getCount() ? aVar.getSectionType() : 0;
        if (sectionType == 0 && sectionType2 != 0) {
            return e.item_rounded_top_light_grey_border_selector;
        }
        if (sectionType == 0 && sectionType2 == 0) {
            return e.item_rounded_light_grey_border_selector;
        }
        return (sectionType == 0 || sectionType2 != 0) ? e.item_light_grey_border_selector : e.item_rounded_bottom_light_grey_border_selector;
    }
}
