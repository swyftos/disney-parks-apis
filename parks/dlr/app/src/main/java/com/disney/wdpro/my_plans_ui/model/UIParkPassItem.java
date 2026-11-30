package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.google.android.gms.common.util.Strings;
import com.google.common.base.o;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class UIParkPassItem extends UIFastPassItem {
    private boolean allDay;
    private boolean overrideTimes;
    private String slot;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.disney.wdpro.my_plans_ui.model.UIParkPassItem$Slot, still in use, count: 1, list:
  (r0v0 com.disney.wdpro.my_plans_ui.model.UIParkPassItem$Slot) from 0x002e: SPUT (r0v0 com.disney.wdpro.my_plans_ui.model.UIParkPassItem$Slot) com.disney.wdpro.my_plans_ui.model.UIParkPassItem.Slot.DEFAULT_SLOT com.disney.wdpro.my_plans_ui.model.UIParkPassItem$Slot
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Slot {
        DAILY("DAILY"),
        TO_CLOSE("TO_CLOSE"),
        FROM_OPEN("FROM_OPEN"),
        OTHER("OTHER");

        public static final Slot DEFAULT_SLOT = new Slot("DAILY");
        private final String value;

        static {
        }

        private Slot(String str) {
            super(str, i);
            this.value = str;
        }

        public static Slot findSlotForValue(String str) {
            if (Strings.isEmptyOrWhitespace(str)) {
                return DEFAULT_SLOT;
            }
            Slot slot = DAILY;
            if (slot.value.equalsIgnoreCase(str)) {
                return slot;
            }
            Slot slot2 = TO_CLOSE;
            if (slot2.value.equalsIgnoreCase(str)) {
                return slot2;
            }
            Slot slot3 = FROM_OPEN;
            if (slot3.value.equalsIgnoreCase(str)) {
                return slot3;
            }
            Slot slot4 = OTHER;
            return slot4.value.equalsIgnoreCase(str) ? slot4 : DEFAULT_SLOT;
        }

        public static Slot valueOf(String str) {
            return (Slot) Enum.valueOf(Slot.class, str);
        }

        public static Slot[] values() {
            return (Slot[]) $VALUES.clone();
        }

        public String getValue() {
            return this.value;
        }
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        UIParkPassItem uIParkPassItem = (UIParkPassItem) obj;
        return o.a(Boolean.valueOf(this.allDay), Boolean.valueOf(uIParkPassItem.allDay)) && o.a(Boolean.valueOf(this.overrideTimes), Boolean.valueOf(uIParkPassItem.overrideTimes)) && o.a(this.slot, uIParkPassItem.slot);
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getCommitmentLevel() {
        return 4;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getPriorityLevel() {
        return 3;
    }

    public String getSlot() {
        return this.slot;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int getViewType() {
        return RecyclerViewConstants.PARK_PASS_VIEW_TYPE;
    }

    public boolean hasOverrideTimes() {
        return this.overrideTimes;
    }

    @Override // com.disney.wdpro.my_plans_ui.model.UIFastPassItem, com.disney.wdpro.my_plans_ui.model.UIItineraryItem
    public int hashCode() {
        return super.hashCode() + o.b(new Object[]{Boolean.valueOf(this.allDay), Boolean.valueOf(this.overrideTimes), this.slot});
    }

    public boolean isAllDay() {
        return this.allDay;
    }

    public void setAllDay(boolean z) {
        this.allDay = z;
    }

    public void setOverrideTimes(boolean z) {
        this.overrideTimes = z;
    }

    public void setSlot(String str) {
        this.slot = str;
    }
}
