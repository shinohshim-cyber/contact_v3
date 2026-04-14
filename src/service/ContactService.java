package service;

import repository.ContactRepository;
import state.ContactState;
import vo.Contact;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ContactService {
    private final ContactState state;
    private final ContactRepository contactRepository;

    public ContactService(ContactState state, ContactRepository contactRepository) {
        this.state = state;
        this.contactRepository = contactRepository;
    }

    public Map<Long, Contact> findAll() {
        System.out.println("[ContactService.findAll()]");
        return contactRepository.findAll();
    }

    public Optional<Contact> findById(Long id) {
        return contactRepository.findById(id);
    }

    public void update(Long id, Contact afterContact) {
        boolean del = false;
        for(Long key : state.getStore().keySet()){
            if(key == id) {
                del = true;
                state.getStore().put(id, afterContact);
                break;
            }
        }
        if(!del){
            System.out.println("수정할 id가 없습니다.");
        }else{
            System.out.println("수정되었습니다.");
        }
    }

    public void delete(Long id) {
        Optional<Contact> contact  = contactRepository.findById(id);
        if(contact.isPresent()){
            contactRepository.delete(id);
        }else{
            System.out.println("존재하지 않는 id입니다.");
        }
    }

    public Map<Long, Contact> search(String name) {
        return contactRepository.search(name);
    }

    public void insert(String name, int age, String phone) {
        System.out.println("[ContactService.insert()]");
        //Contact를 받은 데이터를 갖고 만들어요.
        Long id = state.getNextId();
        Contact contact = new Contact(id, name, age, phone);
        //  repository.ContactRepository.save()를 호출해서
        //  store에 저장
        contactRepository.save(id, contact);
    }
}
