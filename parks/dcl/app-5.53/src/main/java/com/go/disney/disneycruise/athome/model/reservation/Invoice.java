package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Invoice implements Serializable {

    @SerializedName("abd")
    private Cost abd;

    @SerializedName("additionalItems")
    private Cost additionalItems;

    @SerializedName("airFare")
    private Cost airFare;

    @SerializedName(AnalyticsConstants.BALANCE)
    private Balance balance;

    @SerializedName("cost")
    private Cost cost;

    @SerializedName("groundTransfer")
    private GroundTransfer groundTransfer;

    @SerializedName("insurance")
    private Insurance insurance;

    @SerializedName("stateroom")
    private InvoiceStateRoom invoiceStateroom;

    @SerializedName("penalty")
    private Cost penalty;

    @SerializedName("postCruiseHotels")
    private CruiseHotel[] postCruiseHotels;

    @SerializedName("preCruiseHotels")
    private CruiseHotel[] preCruiseHotels;

    @SerializedName("prepaidGratuity")
    private Cost prepaidGratuity;

    @SerializedName("themeParkTickets")
    private Cost themeParkTickets;

    @SerializedName("ticketAndHotel")
    private Cost ticketAndHotel;

    @SerializedName("wedding")
    private Cost wedding;

    public void setCost(Cost cost) {
        this.cost = cost;
    }

    public Cost getCost() {
        return this.cost;
    }

    public void setGroundTransfer(GroundTransfer groundTransfer) {
        this.groundTransfer = groundTransfer;
    }

    public GroundTransfer getGroundTransfer() {
        return this.groundTransfer;
    }

    public void setInsurance(Insurance insurance) {
        this.insurance = insurance;
    }

    public Insurance getInsurance() {
        return this.insurance;
    }

    public void setPrepaidGratuity(Cost prepaidGratuity) {
        this.prepaidGratuity = prepaidGratuity;
    }

    public Cost getPrepaidGratuity() {
        return this.prepaidGratuity;
    }

    public void setBalance(Balance balance) {
        this.balance = balance;
    }

    public Balance getBalance() {
        return this.balance;
    }

    public void setInvoiceStateRoom(InvoiceStateRoom itemStateroom) {
        this.invoiceStateroom = itemStateroom;
    }

    public InvoiceStateRoom getInvoiceStateRoom() {
        return this.invoiceStateroom;
    }

    public Cost getAirFare() {
        return this.airFare;
    }

    public void setAirFare(Cost airFare) {
        this.airFare = airFare;
    }

    public CruiseHotel[] getPreCruiseHotels() {
        return this.preCruiseHotels;
    }

    public void setPreCruiseHotels(CruiseHotel[] preCruiseHotels) {
        this.preCruiseHotels = preCruiseHotels;
    }

    public CruiseHotel[] getPostCruiseHotels() {
        return this.postCruiseHotels;
    }

    public void setPostCruiseHotels(CruiseHotel[] postCruiseHotels) {
        this.postCruiseHotels = postCruiseHotels;
    }

    public Cost getWedding() {
        return this.wedding;
    }

    public void setWedding(Cost wedding) {
        this.wedding = wedding;
    }

    public Cost getPenalty() {
        return this.penalty;
    }

    public void setPenalty(Cost penalty) {
        this.penalty = penalty;
    }

    public Cost getAdditionalItems() {
        return this.additionalItems;
    }

    public void setAdditionalItems(Cost additionalItems) {
        this.additionalItems = additionalItems;
    }

    public Cost getAbd() {
        return this.abd;
    }

    public void setAbd(Cost abd) {
        this.abd = abd;
    }

    public Cost getThemeParkTickets() {
        return this.themeParkTickets;
    }

    public void setThemeParkTickets(Cost themeParkTickets) {
        this.themeParkTickets = themeParkTickets;
    }

    public Cost getTicketAndHotel() {
        return this.ticketAndHotel;
    }

    public void setTicketAndHotel(Cost ticketAndHotel) {
        this.ticketAndHotel = ticketAndHotel;
    }
}
