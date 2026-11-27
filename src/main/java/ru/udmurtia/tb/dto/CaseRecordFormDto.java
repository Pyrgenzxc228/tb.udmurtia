package ru.udmurtia.tb.dto;

import java.time.LocalDate;

public class CaseRecordFormDto {

    private LocalDate reportDate;

    private int totalOnDu;
    private int newCases;
    private int contactsCount;

    private int gduI;
    private int gduIIa;
    private int gduIIb;
    private int gduIII;

    private int ambTotal;
    private int ambVideo;
    private int statTotal;
    private int dayTotal;
    private int interrupted;

    // Геттеры и сеттеры (обязательно сгенерируйте их через Alt+Insert в IntelliJ)
    public LocalDate getReportDate() { return reportDate; }
    public void setReportDate(LocalDate reportDate) { this.reportDate = reportDate; }

    public int getTotalOnDu() { return totalOnDu; }
    public void setTotalOnDu(int totalOnDu) { this.totalOnDu = totalOnDu; }

    public int getNewCases() { return newCases; }
    public void setNewCases(int newCases) { this.newCases = newCases; }

    public int getContactsCount() { return contactsCount; }
    public void setContactsCount(int contactsCount) { this.contactsCount = contactsCount; }

    public int getGduI() { return gduI; }
    public void setGduI(int gduI) { this.gduI = gduI; }

    public int getGduIIa() { return gduIIa; }
    public void setGduIIa(int gduIIa) { this.gduIIa = gduIIa; }

    public int getGduIIb() { return gduIIb; }
    public void setGduIIb(int gduIIb) { this.gduIIb = gduIIb; }

    public int getGduIII() { return gduIII; }
    public void setGduIII(int gduIII) { this.gduIII = gduIII; }

    public int getAmbTotal() { return ambTotal; }
    public void setAmbTotal(int ambTotal) { this.ambTotal = ambTotal; }

    public int getAmbVideo() { return ambVideo; }
    public void setAmbVideo(int ambVideo) { this.ambVideo = ambVideo; }

    public int getStatTotal() { return statTotal; }
    public void setStatTotal(int statTotal) { this.statTotal = statTotal; }

    public int getDayTotal() { return dayTotal; }
    public void setDayTotal(int dayTotal) { this.dayTotal = dayTotal; }

    public int getInterrupted() { return interrupted; }
    public void setInterrupted(int interrupted) { this.interrupted = interrupted; }
}