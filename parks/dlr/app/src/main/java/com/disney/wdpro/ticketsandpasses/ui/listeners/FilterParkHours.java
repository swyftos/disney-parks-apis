package com.disney.wdpro.ticketsandpasses.ui.listeners;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public enum FilterParkHours {
    SOCAL,
    SOCAL_SELECT,
    DELUXE,
    PREMIER,
    SIGNATURE,
    SIGNATURE_PLUS,
    PLATINUM,
    AFT4NEW,
    SILVER,
    PLATPLUS,
    GOLD,
    WEEKDAY_SELECT,
    WATER_PARK,
    WATER_PARK_AFTER_TWO,
    UNKNOWN_PASS;

    public static FilterParkHours getAssociateFilterParkHourValue(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Unsupported/Unknown Annual Pass!");
        }
        switch (str) {
            case "SOCAL-N":
            case "SOCAL":
                return SOCAL;
            case "waterparks-after2-pass_X_A_0_2_RF_AF_SOF":
            case "MDX_AnnualPass_NHF02":
            case "MDX_AnnualPass_NHF12":
                return WATER_PARK_AFTER_TWO;
            case "signature-plus_X_3+_Pk_17_RF_AF_SOF_progenstr":
            case "SIGNTUREPL":
                return SIGNATURE_PLUS;
            case "signature_X_3+_Pk_17_RF_AF_SOF_progenstr":
            case "SIGNTURE":
                return SIGNATURE;
            case "deluxe-annual_X_3+_0_17_RF_AF_SOF_progenstr":
            case "DELUXE-N":
            case "DELUXE":
                return DELUXE;
            case "SOCAL_SELECT":
            case "SOCALSEL-N":
            case "socal-select-annual_X_3+_0_17_RF_AF_SOF_progenstr":
            case "SOCALSEL":
                return SOCAL_SELECT;
            case "MDX_AnnualPass_NH001":
            case "MDX_AnnualPass_NH011":
                return WATER_PARK;
            case "MDX_AnnualPass_NV02D":
                return PREMIER;
            case "MDX_AnnualPass_NW002":
            case "MDX_AnnualPass_NW012":
            case "MDX_AnnualPass_NWF04":
            case "MDX_AnnualPass_NWF14":
            case "MDX_AnnualPass_NWV04":
            case "MDX_AnnualPass_NWV14":
            case "MDX_AnnualPass_NWVA4":
            case "MDX_AnnualPass_NWVB4":
                return PLATINUM;
            case "MDX_AnnualPass_NW004":
            case "MDX_AnnualPass_NW014":
            case "MDX_AnnualPass_NWF07":
            case "MDX_AnnualPass_NWF17":
            case "MDX_AnnualPass_NWVA6":
            case "MDX_AnnualPass_NWVB6":
                return PLATPLUS;
            case "MDX_AnnualPass_NWF02":
            case "MDX_AnnualPass_NWF12":
            case "MDX_AnnualPass_NWVA2":
            case "MDX_AnnualPass_NWVB2":
                return GOLD;
            case "MDX_AnnualPass_NYF02":
            case "MDX_AnnualPass_NYF12":
                return SILVER;
            case "MDX_AnnualPass_NYF04":
            case "MDX_AnnualPass_NYF14":
                return WEEKDAY_SELECT;
            case "MDX_AnnualPass_NYF06":
            case "MDX_AnnualPass_NYF16":
                return AFT4NEW;
            case "PREMIER":
            case "CLUB33":
                return PREMIER;
            case "PREMIUM":
            case "PREMIUM-N":
                return PREMIER;
            default:
                throw new IllegalArgumentException("Unsupported/Unknown Annual Pass!");
        }
    }
}
