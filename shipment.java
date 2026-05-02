// Shipment.java
package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="shipment")
public class Shipment 
{
    @Id
    private int id;
    private String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;
    private String source;
    private String destination;

    public Shipment() {}

    public Shipment(int id, String name, Date date, String status, String source, String destination) 
    {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
        this.source = source;
        this.destination = destination;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
}