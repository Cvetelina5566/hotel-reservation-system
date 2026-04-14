@Entity
@Data
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate checkIn;
    private LocalDate checkOut;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany
    @JoinTable(
      name = "reservation_services", 
      joinColumns = @JoinColumn(name = "reservation_id"), 
      inverseJoinColumns = @JoinColumn(name = "service_id"))
    private List<HotelService> services;
}

